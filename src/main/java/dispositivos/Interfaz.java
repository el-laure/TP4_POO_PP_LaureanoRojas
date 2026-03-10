package dispositivos;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import almacen.*;

public class Interfaz extends JFrame {

    private JTextArea areaSalida;

    private JTextField tfPrecio;
    private JTextField tfDescripcion;
    private JTextField tfColor;
    private JTextField tfCilindros;
    private JTextField tfCilindrada;
    private JTextField tfPeso;

    private JRadioButton rbMotor;
    private JRadioButton rbCarroceria;
    private JRadioButton rbVehiculo;

    private DefaultListModel<String> modeloLista;
    private JList<String> lista;

    private JButton btnCrear;
    private JButton btnMostrar;

    private ArrayList<Motor> motores = new ArrayList<>();
    private ArrayList<Carroceria> carrocerias = new ArrayList<>();
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();

    public Interfaz(){

        setTitle("SISTEMA DE GESTIÓN DE INVENTARIOS PARA VEHÍCULOS");
        setSize(750,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        construirAreaTexto();
        construirPanelCampos();
        construirPanelRadios();
        construirLista();
        construirBotones();

        setVisible(true);
    }

    private void construirAreaTexto(){

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Salida"));

        add(scroll,BorderLayout.CENTER);
    }

    private void construirPanelCampos(){

        JPanel panelCampos = new JPanel(new GridLayout(6,2));

        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos"));

        tfPrecio = new JTextField();
        tfDescripcion = new JTextField();
        tfColor = new JTextField();
        tfCilindros = new JTextField();
        tfCilindrada = new JTextField();
        tfPeso = new JTextField();

        panelCampos.add(new JLabel("Precio"));
        panelCampos.add(tfPrecio);

        panelCampos.add(new JLabel("Descripcion"));
        panelCampos.add(tfDescripcion);

        panelCampos.add(new JLabel("Color"));
        panelCampos.add(tfColor);

        panelCampos.add(new JLabel("Cilindros"));
        panelCampos.add(tfCilindros);

        panelCampos.add(new JLabel("Cilindrada"));
        panelCampos.add(tfCilindrada);

        panelCampos.add(new JLabel("Peso"));
        panelCampos.add(tfPeso);

        deshabilitarCampos();

        add(panelCampos,BorderLayout.NORTH);
    }

    private void construirPanelRadios(){

        JPanel panelRadios = new JPanel(new GridLayout(3,1));

        panelRadios.setBorder(BorderFactory.createTitledBorder("Tipo"));

        rbMotor = new JRadioButton("Motor");
        rbCarroceria = new JRadioButton("Carroceria");
        rbVehiculo = new JRadioButton("Vehiculo");

        ButtonGroup grupo = new ButtonGroup();

        grupo.add(rbMotor);
        grupo.add(rbCarroceria);
        grupo.add(rbVehiculo);

        panelRadios.add(rbMotor);
        panelRadios.add(rbCarroceria);
        panelRadios.add(rbVehiculo);

        rbMotor.addActionListener(e -> activarMotor());
        rbCarroceria.addActionListener(e -> activarCarroceria());
        rbVehiculo.addActionListener(e -> activarVehiculo());

        add(panelRadios,BorderLayout.WEST);
    }

    private void construirLista(){

        modeloLista = new DefaultListModel<>();
        lista = new JList<>(modeloLista);

        JScrollPane scrollLista = new JScrollPane(lista);
        scrollLista.setBorder(BorderFactory.createTitledBorder("Objetos"));

        add(scrollLista,BorderLayout.EAST);
    }

    private void construirBotones(){

        JPanel panelBotones = new JPanel();

        btnCrear = new JButton("Crear");
        btnMostrar = new JButton("Mostrar");

        panelBotones.add(btnCrear);
        panelBotones.add(btnMostrar);

        btnCrear.addActionListener(e -> crearObjeto());
        btnMostrar.addActionListener(e -> mostrarObjeto());

        add(panelBotones,BorderLayout.SOUTH);
    }

    private void deshabilitarCampos(){

        tfPrecio.setEnabled(false);
        tfDescripcion.setEnabled(false);
        tfColor.setEnabled(false);
        tfCilindros.setEnabled(false);
        tfCilindrada.setEnabled(false);
        tfPeso.setEnabled(false);
    }

    private void activarMotor(){

        deshabilitarCampos();

        tfPrecio.setEnabled(true);
        tfCilindros.setEnabled(true);
        tfCilindrada.setEnabled(true);
    }

    private void activarCarroceria(){

        deshabilitarCampos();

        tfPrecio.setEnabled(true);
        tfDescripcion.setEnabled(true);
        tfColor.setEnabled(true);
    }

    private void activarVehiculo(){

        deshabilitarCampos();

        tfPeso.setEnabled(true);
    }

    private void crearObjeto(){

        try{

            if(rbMotor.isSelected()){

                float precio = Float.parseFloat(tfPrecio.getText());
                int cilindros = Integer.parseInt(tfCilindros.getText());
                int cilindrada = Integer.parseInt(tfCilindrada.getText());

                Motor m = new Motor(precio,cilindros,cilindrada);

                motores.add(m);

                modeloLista.addElement("Motor #" + m.numero);

            }

            if(rbCarroceria.isSelected()){

                float precio = Float.parseFloat(tfPrecio.getText());
                String desc = tfDescripcion.getText();
                String color = tfColor.getText();

                Carroceria c = new Carroceria(precio,desc,color);

                carrocerias.add(c);

                modeloLista.addElement("Carroceria #" + c.numero);

            }

            if(rbVehiculo.isSelected()){

                if(motores.isEmpty() || carrocerias.isEmpty()){
                    JOptionPane.showMessageDialog(this,"Debe existir al menos un motor y una carroceria");
                    return;
                }

                int peso = Integer.parseInt(tfPeso.getText());

                Motor m = motores.get(0);
                Carroceria c = carrocerias.get(0);

                Vehiculo v = new Vehiculo(peso,c,m);

                vehiculos.add(v);

                modeloLista.addElement("Vehiculo peso " + peso);

            }

            limpiarCampos();

        }catch(Exception ex){

            JOptionPane.showMessageDialog(this,"Datos incorrectos");

        }
    }

    private void mostrarObjeto(){

        int index = lista.getSelectedIndex();

        if(index == -1){
            return;
        }

        String texto = modeloLista.get(index);

        areaSalida.append(texto + "\n");

    }

    private void limpiarCampos(){

        tfPrecio.setText("");
        tfDescripcion.setText("");
        tfColor.setText("");
        tfCilindros.setText("");
        tfCilindrada.setText("");
        tfPeso.setText("");

        deshabilitarCampos();
    }
}