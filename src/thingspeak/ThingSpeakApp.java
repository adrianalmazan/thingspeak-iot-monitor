package thingspeak;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ThingSpeakApp extends JFrame {

    private static final String CHANNEL_ID = "3349649";
    private static final String WRITE_API_KEY = "1LAL4DHQ0KT9A77A";
    private static final String READ_API_KEY = "L24P02ZJY4LM9PGF";

    private JTextField cargaInput;
    private JTextField coherenciaInput;
    private JTextField emocionInput;
    private JTextField latenciaInput;
    private JTextField consumoInput;

    private JTextArea outputArea;

    public ThingSpeakApp() {

        setTitle("NeuroBotics IoT Monitor - ThingSpeak");
        setSize(1100, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBorder(new EmptyBorder(20, 25, 20, 25));
        main.setBackground(new Color(24, 28, 34));

        JLabel title = new JLabel("NeuroBotics IoT Monitor");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(new Color(0, 255, 180));

        JLabel subtitle = new JLabel(
                "Gestión de canal IoT en ThingSpeak - Monitorización de estabilidad cognitiva"
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setForeground(Color.WHITE);
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(24, 28, 34));
        header.add(title);
        header.add(subtitle);

        cargaInput = new JTextField();
        coherenciaInput = new JTextField();
        emocionInput = new JTextField();
        latenciaInput = new JTextField();
        consumoInput = new JTextField();

        JPanel cardsContainer = new JPanel();
        cardsContainer.setLayout(
                new BoxLayout(cardsContainer, BoxLayout.Y_AXIS)
        );
        cardsContainer.setBackground(new Color(24, 28, 34));
        JPanel row1 = new JPanel(
                new GridLayout(1, 2, 20, 0)
        );
        row1.setBackground(new Color(24, 28, 34));
        row1.add(
                createCard(
                        "Carga cognitiva (%)",
                        cargaInput,
                        "0 - 100"
                )
        );
        row1.add(
                createCard(
                        "Nivel de coherencia",
                        coherenciaInput,
                        "0 - 100"
                )
        );
        JPanel row2 = new JPanel(
                new GridLayout(1, 2, 20, 0)
        );

        row2.setBackground(new Color(24, 28, 34));
        row2.add(
                createCard(
                        "Intensidad emocional",
                        emocionInput,
                        "0 - 100"
                )
        );
        row2.add(
                createCard(
                        "Latencia de inferencia",
                        latenciaInput,
                        "milisegundos"
                )
        );
        JPanel row3 = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 0, 0)
        );
        row3.setBackground(new Color(24, 28, 34));
        row3.add(
                createCard(
                        "Consumo energético",
                        consumoInput,
                        "vatios (W)"
                )
        );
        cardsContainer.add(row1);
        cardsContainer.add(Box.createVerticalStrut(20));
        cardsContainer.add(row2);
        cardsContainer.add(Box.createVerticalStrut(10));
        cardsContainer.add(row3);

        JButton simulateButton =
                createButton("Generar muestra");
        JButton sendButton =
                createButton("Enviar datos");
        JButton readButton =
                createButton("Leer últimos datos");
        JButton clearButton =
                createButton("Limpiar");
        JPanel buttons = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER,
                        15,
                        10
                )
        );

        buttons.setBackground(new Color(24, 28, 34));
        buttons.add(simulateButton);
        buttons.add(sendButton);
        buttons.add(readButton);
        buttons.add(clearButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(
                new Font("Consolas", Font.PLAIN, 15)
        );

        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBackground(new Color(15, 18, 22));
        outputArea.setForeground(new Color(0, 255, 140));
        outputArea.setCaretColor(Color.WHITE);

        JScrollPane scroll =
                new JScrollPane(outputArea);
        scroll.setPreferredSize(
                new Dimension(1000, 190)
        );
        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(0, 255, 180)
                        ),
                        "Panel de respuesta de ThingSpeak"
                )
        );
        JPanel center =
                new JPanel(
                        new BorderLayout(15, 15)
                );

        center.setBackground(new Color(24, 28, 34));
        center.add(cardsContainer, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(scroll, BorderLayout.SOUTH);
        
        add(main);

        simulateButton.addActionListener(
                e -> generateSample()
        );
        sendButton.addActionListener(
                e -> sendData()
        );
        readButton.addActionListener(
                e -> readData()
        );
        clearButton.addActionListener(
                e -> clearFields()
        );
    }

    private JPanel createCard(
            String title,
            JTextField input,
            String helpText
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout(8, 8)
                );
        card.setPreferredSize(
                new Dimension(490, 130)
        );
        card.setBackground(
                new Color(35, 40, 48)
        );
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(0, 255, 180)
                        ),
                        new EmptyBorder(
                                15,
                                15,
                                15,
                                15
                        )
                )
        );

        JLabel label = new JLabel(title);
        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );
        label.setForeground(
                new Color(0, 255, 180)
        );
        JLabel help =
                new JLabel(helpText);
        help.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );
        help.setForeground(
                new Color(190, 190, 190)
        );
        input.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        input.setHorizontalAlignment(
                JTextField.LEFT
        );
        input.setBackground(
                new Color(55, 60, 70)
        );
        input.setForeground(Color.WHITE);
        input.setCaretColor(Color.WHITE);
        input.setBorder(
                BorderFactory.createEmptyBorder(
                        8,
                        15,
                        8,
                        15
                )
        );

        card.add(label, BorderLayout.NORTH);
        card.add(input, BorderLayout.CENTER);
        card.add(help, BorderLayout.SOUTH);
        return card;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );
        button.setFocusPainted(false);
        button.setPreferredSize(
                new Dimension(190, 45)
        );
        button.setBackground(
                new Color(0, 120, 215)
        );
        button.setForeground(Color.WHITE);
        button.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        15
                )
        );
        return button;
    }

    private void sendData() {
        try {
            if (!validateInputs()) {
                return;
            }

            String url =
                    "https://api.thingspeak.com/update?api_key="
                            + WRITE_API_KEY
                            + "&field1="
                            + encode(cargaInput.getText())
                            + "&field2="
                            + encode(coherenciaInput.getText())
                            + "&field3="
                            + encode(emocionInput.getText())
                            + "&field4="
                            + encode(latenciaInput.getText())
                            + "&field5="
                            + encode(consumoInput.getText());

            String response =
                    executeGet(url);

            outputArea.setText(
                    "OPERACIÓN: ESCRITURA DE DATOS\n\n"

                            + "Canal ThingSpeak: "
                            + CHANNEL_ID
                            + "\n\n"

                            + "DATOS ENVIADOS:\n\n"

                            + "• Carga cognitiva: "
                            + cargaInput.getText()
                            + " %\n\n"

                            + "• Nivel de coherencia: "
                            + coherenciaInput.getText()
                            + "\n\n"

                            + "• Intensidad emocional: "
                            + emocionInput.getText()
                            + "\n\n"

                            + "• Latencia de inferencia: "
                            + latenciaInput.getText()
                            + " ms\n\n"

                            + "• Consumo energético: "
                            + consumoInput.getText()
                            + " W\n\n"

                            + "RESPUESTA DE THINGSPEAK:\n\n"

                            + response
                            + "\n\n"

                            + "RESULTADO:\n"

                            + "Si la respuesta es mayor que 0, "
                            + "el registro se ha almacenado correctamente."
            );

            outputArea.setCaretPosition(0);

        } catch (Exception ex) {
            outputArea.setText(
                    "ERROR AL ENVIAR DATOS:\n\n"
                            + ex.getMessage()
            );
            outputArea.setCaretPosition(0);
        }
    }

    private void readData() {
        try {
            String url =
                    "https://api.thingspeak.com/channels/"
                            + CHANNEL_ID
                            + "/feeds.json?api_key="
                            + READ_API_KEY
                            + "&results=1";

            String response =
                    executeGet(url);
            String carga =
                    extractValue(response, "field1");
            String coherencia =
                    extractValue(response, "field2");
            String emocion =
                    extractValue(response, "field3");
            String latencia =
                    extractValue(response, "field4");
            String consumo =
                    extractValue(response, "field5");
            String fecha =
                    extractValue(response, "created_at");

            outputArea.setText(
                    "OPERACIÓN: LECTURA DE DATOS\n\n"

                            + "Canal ThingSpeak: "
                            + CHANNEL_ID
                            + "\n\n"

                            + "ÚLTIMO REGISTRO RECIBIDO\n\n"

                            + "• Carga cognitiva: "
                            + carga
                            + " %\n\n"

                            + "• Nivel de coherencia: "
                            + coherencia
                            + "\n\n"

                            + "• Intensidad emocional: "
                            + emocion
                            + "\n\n"

                            + "• Latencia de inferencia: "
                            + latencia
                            + " ms\n\n"

                            + "• Consumo energético: "
                            + consumo
                            + " W\n\n"

                            + "Fecha del registro:\n"
                            + fecha
            );

            outputArea.setCaretPosition(0);

        } catch (Exception ex) {
            outputArea.setText(
                    "ERROR AL LEER DATOS:\n\n"
                            + ex.getMessage()
            );
            outputArea.setCaretPosition(0);
        }
    }

    private String extractValue(
            String json,
            String fieldName
    ) {
        Pattern pattern =
                Pattern.compile(
                        "\""
                                + fieldName
                                + "\":\"(.*?)\""
                );
        Matcher matcher =
                pattern.matcher(json);

        String value = "Sin dato";
        while (matcher.find()) {
            value = matcher.group(1);
        }

        return value;
    }

    private void generateSample() {
        Random random = new Random();
        
        cargaInput.setText(
                String.valueOf(
                        40 + random.nextInt(51)
                )
        );
        coherenciaInput.setText(
                String.valueOf(
                        50 + random.nextInt(41)
                )
        );
        emocionInput.setText(
                String.valueOf(
                        20 + random.nextInt(61)
                )
        );
        latenciaInput.setText(
                String.valueOf(
                        80 + random.nextInt(171)
                )
        );
        consumoInput.setText(
                String.valueOf(
                        20 + random.nextInt(81)
                )
        );
        outputArea.setText(
                "MUESTRA SIMULADA GENERADA CORRECTAMENTE\n\n"

                        + "Los valores generados representan "
                        + "una simulación de datos recogidos "

                        + "por un sistema IoT de monitorización "
                        + "de estabilidad cognitiva."
        );
        outputArea.setCaretPosition(0);
    }

    private void clearFields() {

        cargaInput.setText("");
        coherenciaInput.setText("");
        emocionInput.setText("");
        latenciaInput.setText("");
        consumoInput.setText("");
        outputArea.setText("");
        outputArea.setCaretPosition(0);
    }

    private boolean validateInputs() {
        try {
            int carga =
                    Integer.parseInt(
                            cargaInput.getText()
                    );
            int coherencia =
                    Integer.parseInt(
                            coherenciaInput.getText()
                    );
            int emocion =
                    Integer.parseInt(
                            emocionInput.getText()
                    );
            int latencia =
                    Integer.parseInt(
                            latenciaInput.getText()
                    );
            int consumo =
                    Integer.parseInt(
                            consumoInput.getText()
                    );
            if (

                    carga < 0
                            || carga > 100

                            || coherencia < 0
                            || coherencia > 100

                            || emocion < 0
                            || emocion > 100

                            || latencia < 0

                            || consumo < 0

            ) {
                JOptionPane.showMessageDialog(
                        this,

                        "Los tres primeros valores deben "
                                + "estar entre 0 y 100.\n\n"

                                + "La latencia y el consumo "
                                + "energético deben ser positivos.",

                        "Datos no válidos",
                        JOptionPane.WARNING_MESSAGE
                );
                return false;
            }
            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Todos los campos deben contener "
                            + "valores numéricos.",

                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
    }

    private String executeGet(
            String urlString
    ) throws Exception {

        URI uri =
                new URI(urlString);
        HttpURLConnection connection =
                (HttpURLConnection)
                        uri.toURL().openConnection();
        connection.setRequestMethod("GET");

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(
                                connection.getInputStream()
                        )
                );
        StringBuilder response =
                new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line)
                    .append("\n");
        }
        reader.close();
        connection.disconnect();
        return response.toString();
    }

    private String encode(String value) {
        return URLEncoder.encode(
                value,
                StandardCharsets.UTF_8
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new ThingSpeakApp().setVisible(true)
        );
    }
}