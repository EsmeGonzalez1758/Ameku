package com.example.ameku.data;

public class BancoExamen {

    public static String[][] preguntasNivel1 = {
            {"¿Qué concepto introdujo el modelo IAS?",
                    "Lenguaje ensamblador", "Programa almacenado", "Multiprocesamiento", "Computación cuántica", "Programa almacenado"},
            {"¿Cuál es la función principal de la ALU en el modelo IAS?",
                    "Almacenar datos", "Interpretar instrucciones", "Realizar operaciones aritméticas", "Controlar la entrada/salida", "Realizar operaciones aritméticas"},
            {"¿Qué parte del IAS transfiere datos desde el exterior hacia el sistema?",
                    "Salida", "Entrada", "Memoria", "Control", "Entrada"},
            {"¿Qué empresa desarrolló el UNIVAC I?",
                    "IBM", "DEC", "Eckert-Mauchly", "Intel", "Eckert-Mauchly"},
            {"¿Qué componente reemplazó a los tubos de vacío en la segunda generación?",
                    "Circuito integrado", "Transistor", "Microprocesador", "Núcleo magnético", "Transistor"},
            {"¿Qué lenguaje de programación surgió en la segunda generación?",
                    "HTML", "Python", "FORTRAN", "Java", "FORTRAN"},
            {"¿Qué permitió la miniaturización en la tercera generación?",
                    "Tubos de vacío", "Transistores", "Circuitos integrados", "Núcleos magnéticos", "Circuitos integrados"},
            {"¿Qué empresa creó el primer chip de memoria semiconductor?",
                    "Intel", "Fairchild", "IBM", "Motorola", "Fairchild"},
            {"¿Qué microprocesador fue creado por Intel en 1971?",
                    "8008", "8086", "4004", "Pentium", "4004"},
            {"¿Qué arquitectura usa una sola memoria para datos e instrucciones?",
                    "Harvard", "Segmentada", "Cuántica", "Von Neumann", "Von Neumann"},
            {"¿Qué ventaja ofrece la arquitectura Harvard?",
                    "Menor velocidad", "Acceso simultáneo a datos e instrucciones", "Menor capacidad de memoria", "Uso de tubos de vacío", "Acceso simultáneo a datos e instrucciones"},
            {"¿Qué modelo de arquitectura divide el procesamiento en etapas?",
                    "Harvard", "Segmentada", "Cuántica", "UMA", "Segmentada"},
            {"¿Qué modelo de acceso a memoria mejora el rendimiento distribuido?",
                    "UMA", "NUMA", "COMA", "RAM", "NUMA"},
            {"¿Qué tipo de arquitectura usa qubits?",
                    "Harvard", "Segmentada", "Cuántica", "Von Neumann", "Cuántica"},
            {"¿Qué parte del IAS interpreta y ejecuta instrucciones?",
                    "Memoria", "Entrada", "Control Central", "Salida", "Control Central"}
    };

    public static String[][] preguntasNivel2 = {
            {"¿Cuál es la función de la unidad de control en la CPU?",
                    "Almacenar datos", "Realizar operaciones lógicas", "Dirigir el funcionamiento del computador", "Traducir señales analógicas", "Dirigir el funcionamiento del computador"},
            {"¿Qué tipo de memoria guarda datos de forma indefinida?",
                    "Caché", "RAM", "Memoria secundaria", "Registro", "Memoria secundaria"},
            {"¿Qué tipo de memoria es más cercana al procesador?",
                    "RAM", "ROM", "Caché L1", "Caché L3", "Caché L1"},
            {"¿Qué componente realiza operaciones como AND, OR y NOT?",
                    "Unidad de control", "Registro", "ALU", "DMA", "ALU"},
            {"¿Qué tipo de E/S permite que la CPU controle toda la operación?",
                    "E/S por interrupciones", "E/S programada", "DMA", "E/S remota", "E/S programada"},
            {"¿Qué tipo de bus conecta la CPU con la RAM para definir direcciones?",
                    "Bus de datos", "Bus de control", "Bus de direcciones", "Bus de periféricos", "Bus de direcciones"},
            {"¿Qué tipo de memoria está hecha de chips de silicio?",
                    "Caché", "Semiconductora", "Magnética", "Óptica", "Semiconductora"},
            {"¿Qué componente permite la comunicación entre ALU, registros y unidad de control?",
                    "Memoria secundaria", "Interconexiones", "Bus de datos", "DMA", "Interconexiones"},
            {"¿Qué tipo de acceso permite transferencias grandes de datos sin intervención directa de la CPU?",
                    "E/S programada", "E/S por interrupciones", "DMA", "Registro", "DMA"},
            {"¿Qué tipo de bus puede transferir 2 o 4 bytes?",
                    "Bus de direcciones", "Bus de control", "Bus de datos", "Bus de periféricos", "Bus de datos"},
            {"¿Cuál de las siguientes es la función básica de la computadora relacionada con la comunicación remota?",
                    "Procesamiento de datos", "Almacenamiento de datos", "Transferencia de datos", "Control", "Transferencia de datos"},
            {"¿Qué componente de la CPU se encarga de almacenar temporalmente la dirección de la próxima instrucción a ejecutar?",
                    "ALU (Unidad Aritmético-Lógica)", "Unidad de Control", "Registros (Contador de Programa)", "Módulos E/S", "Registros (Contador de Programa)"},
            {"¿Qué fase del ciclo de instrucción se encarga de interpretar el código de operación de la instrucción actual?",
                    "Fetch", "Decodificación", "Ejecución", "Control", "Decodificación"},
            {"La memoria caché L1, en comparación con la L3, se caracteriza por tener:",
                    "Menor velocidad y mayor capacidad.", "Mayor velocidad y mayor capacidad.", "Mayor velocidad y menor capacidad.", "Ser solo de lectura (ROM).", "Mayor velocidad y menor capacidad."},
            {"En el contexto de un Módulo de E/S, ¿cuál es su función principal con respecto a un dispositivo externo (periférico)?",
                    "Realizar operaciones aritméticas complejas.", "Definir la cantidad de direcciones de memoria.", "Traducir las señales del dispositivo y mantener el protocolo.", "Almacenar datos de forma indefinida.", "Traducir las señales del dispositivo y mantener el protocolo."}
    };


    public static String[][] preguntasNivel3 = {
            {"¿Qué instrucción se utiliza para especificar de manera explícita un orden de ejecución diferente al secuencial?",
                    "Load", "Store", "Add", "Jump o Branch", "Jump o Branch"},
            {"¿Cuál es el término para el código binario (patrón de bits) que define la operación en una instrucción de máquina?",
                    "Operando", "Opcode", "Offset", "Registro", "Opcode"},
            {"¿Cuál es la meta principal de una arquitectura RISC?",
                    "Aumentar el conjunto de instrucciones (Complex Instruction-Set)", "Ejecutar operaciones de rápido uso", "Usar solo instrucciones tipo I", "Almacenar datos exclusivamente en memoria", "Ejecutar operaciones de rápido uso"},
            {"En una instrucción de tipo R, ¿dónde se almacena el resultado de la operación?",
                    "En el campo", "En el registro", "En el registro D", "En el campo", "En el registro D"},
            {"¿Qué campo en las instrucciones tipo R sirve como extensión del opcode?",
                    "Campo de 16 bits", "Campo cantidad de corrimiento (sh)", "Campo función (fn)", "Campo rt", "Campo función (fn)"},
            {"¿Cómo se interpreta el campo de 16 bits en las instrucciones load, store o branch?",
                    "Como la dirección de destino del salto", "Como un opcode extendido", "Como un offset (desplazamiento) o dirección relativa", "Como una palabra completa de 32 bits", "Como un offset (desplazamiento) o dirección relativa"},
            {"¿Qué se transfiere entre memoria y registro mediante las instrucciones load y store?",
                    "Palabras completas (32 bits)", "Mitades de palabra (16 bits)", "Bits individuales", "Solo la dirección de memoria", "Palabras completas (32 bits)"},
            {"¿Qué campo de una instrucción de formato I especifica el registro que es destino de datos para cargar y fuente de datos para almacenar?",
                    "Campo rs", "Campo rd", "Campo rt", "Campo fn", "Campo rt"},
            {"¿Qué registro se usa como el otro operando de la instrucción para cargar una pequeña constante ( bits o menos) en un registro?",
                    "El registro rt", "El registro rd", "El registro rs", "El registro $zero", "El registro $zero"},
            {"¿Qué instrucción permite cargar un valor arbitrario de 16 bits en la mitad superior de un registro, mientras la inferior se fija en 0?",
                    "add", "lui", "jr", "store", "lui"},
            {"¿Qué especifica la instrucción Jump Register (jr)?",
                    "La dirección de la siguiente instrucción en secuencia.", "Un registro que retiene la dirección blanco de salto.", "El operando de destino de una operación aritmética.", "Un desplazamiento de 16 bits.", "Un registro que retiene la dirección blanco de salto."},
            {"¿Cuál de las siguientes no es una instrucción que especifique un orden de ejecución diferente al secuencial, según el texto?",
                    "Jump", "Branch", "Add", "Jump Register", "Add"},
            {"En las instrucciones load, store o branch, ¿a qué se debe agregar el offset para obtener la dirección de memoria o la transferencia de control?",
                    "Al campo rt", "Al valor (base) en el registro rs (contador de programa)", "Al opcode", "Al campo función (fn)", "Al valor (base) en el registro rs (contador de programa)"},
            {"¿Qué técnica de la CPU se considera para hacer que las instrucciones se realicen de manera rápida mediante etapas y procesamiento simultáneo?",
                    "Opcode", "Jump Register", "Pipeline de instrucciones", "Reduced Instruction-Set Computer", "Pipeline de instrucciones"},
            {"El proceso del Pipeline de instrucciones logra que, mientras unas instrucciones se están ejecutando, ¿qué sucede con otras?",
                    "Se están almacenando.", "Se están buscando.", "Se están bifurcando.", "Se están cargando constantes.", "Se están buscando."}
    };
    public static String[][] preguntasNivel4 = {
            {"¿Cuál es el propósito del campo (función) en una instrucción de tipo R (Registro) dentro de la arquitectura RISC?",
                    "Almacenar el operando de destino.", "Especificar el offset de memoria.", "Servir como una extensión del opcode para definir más operaciones.", "Contener la cantidad de corrimiento constante.", "Servir como una extensión del opcode para definir más operaciones."},
            {"¿Qué instrucción permite cargar un valor de 16 bits en la mitad superior de un registro, fijando la mitad inferior a cero?",
                    "add con $zero", "jr (Jump Register)", "move", "lui", "lui"},
            {"¿Cuál de las siguientes es una función básica de un computador, según el Subtema 1?",
                    "Virtualización de hardware.", "Transferencia de datos.", "Compilación de código.", "Cifrado de memoria.", "Transferencia de datos."},
            {"¿Qué componente de la CPU se encarga de interpretar las instrucciones y generar las señales de control?",
                    "ALU (Unidad Aritmético-Lógica)", "Registros", "Unidad de Control (UC)", "Bus de Direcciones", "Unidad de Control (UC)"},
            {"¿Qué significa un \"Fallo (Miss)\" en el contexto de la Memoria Caché?",
                    "Que el dato se encuentra en la Memoria Principal.", "Que el procesador se detiene.", "Que el dato solicitado por la CPU no se encuentra en la caché.", "Que la caché está llena.", "Que el dato solicitado por la CPU no se encuentra en la caché."},
            {"¿Cuál es la principal desventaja del Lenguaje Ensamblador relacionada con la portabilidad?",
                    "La falta de sintaxis de alto nivel.", "El gran tamaño de los programas.", "Los programas son específicos para una arquitectura.", "Requiere un manejo complejo del hardware.", "Los programas son específicos para una arquitectura."},
            {"En la estructura de un programa ensamblador, ¿qué elemento se utiliza para dar referencias simbólicas a direcciones de instrucciones o datos?",
                    "Directivas", "Comentarios", "Pseudo-instrucciones", "Etiquetas", "Etiquetas"},
            {"En las directivas de MASM, la directiva . se utiliza para:",
                    "Señalar la sección del código ejecutable.", "Indicar la sección donde se declaran las variables.", "Establecer el tamaño de la pila.", "Definir el modelo de memoria.", "Indicar la sección donde se declaran las variables."},
            {"En el modelo de memoria Tiny (diminuto), ¿cómo se distribuye el código y los datos?",
                    "Un segmento de código y un segmento de datos.", "Múltiples segmentos de código y datos.", "Consiste en un solo segmento que alberga tanto el código como los datos.", "Un segmento de código y múltiples segmentos de datos.", "Consiste en un solo segmento que alberga tanto el código como los datos."},
            {"¿Qué instrucción se utiliza para invocar un procedimiento de interrupción y debe tener el parámetro de la rutina específica cargado en el registro AH?",
                    "call", "IRET", "JMP", "INT", "INT"},
            {"¿Qué acción realiza la CPU al ejecutar la instrucción antes de saltar a la dirección del procedimiento?",
                    "Desactiva todas las interrupciones de hardware.", "Carga el valor del registro en la pila.", "Almacena la dirección de la instrucción siguiente (dirección de retorno) en la pila.", "Ajusta incondicionalmente el apuntador de instrucciones.", "Almacena la dirección de la instrucción siguiente (dirección de retorno) en la pila."},
            {"En la instrucción aritmética (resta), ¿dónde se almacena el resultado de la operación?",
                    "En el operando de origen, mientras que el destino se mantiene.", "En el registro .", "En el registro .", "En el operando de destino.", "En el operando de destino."},
            {"¿Qué instrucción lógica aplica una operación NOT booleana sobre el operando de destino?",
                    "AND", "XOR", "OR", "NOT", "NOT"},
            {"¿Qué registro utiliza la instrucción LOOP como contador, el cual se decrementa automáticamente en cada iteración del ciclo?",
                    "AX", "EAX", "ECX (o CX en modo real)", "DX", "ECX (o CX en modo real)"},
            {"¿Cuál es el nivel más básico de programación, que consiste en secuencias binarias de 0 y 1, ejecutadas directamente por el procesador?",
                    "Lenguaje Ensamblador", "Lenguaje de Alto Nivel", "Lenguaje Máquina", "Código Intermedio", "Lenguaje Máquina"}
    };

    public static String[][] preguntasNivel5 = {
            {"¿Cuál es la función del Encapsulado?",
                    "Almacenar instrucciones y datos de manera volátil.", "Realizar operaciones de punto flotante.", "Proteger el chip de silicio de la oxidación y facilitar su conexión a la placa base", "Servir como medio de comunicación con la Memoria RAM.", "Proteger el chip de silicio de la oxidación y facilitar su conexión a la placa base"},
            {"¿Cuál es la principal ventaja de utilizar la Memoria Caché?",
                    "Aumenta la capacidad de la Memoria RAM.", "Acceder rápidamente a datos probables, evitando usar la RAM.", "Permite la comunicación a través de los puertos.", "Mantiene los datos en caso de fallo eléctrico.", "Acceder rápidamente a datos probables, evitando usar la RAM."},
            {"¿Qué memoria caché está integrada directamente en el microprocesador?",
                    "Memoria RAM.", "Caché L3.", "Caché L1.", "Caché L2.", "Caché L1."},
            {"El Coprocesador Matemático se especializa en:",
                    "Operaciones lógicas (AND, OR, NOT).", "Cálculos de punto flotante (números decimales).", "Acceso a la memoria y almacenamiento de datos.", "Traducción de código máquina a código de alto nivel.", "Cálculos de punto flotante (números decimales)."},
            {"¿Cuántos Registros (pequeñas memorias internas) hay en total en el microprocesador, según las fichas?",
                    "8.", "16.", "32.", "64.", "32."},
            {"¿Qué arquitectura de CPU se caracteriza por utilizar a menudo la microprogramación para interpretar cada instrucción como un pequeño programa?",
                    "CISC (Complex Instruction Set Computer).", "RISC (Reduced Instruction Set Computer).", "Arquitectura Multinúcleo.", "MPU (Microprocesadora).", "CISC (Complex Instruction Set Computer)."},
            {"¿Qué característica definía al microprocesador 8086?",
                    "Bus de datos de 8 bits.", "Bus de datos de 16 bits y bus de direcciones de 20 bits.", "Uso de microprogramación.", "Funcionamiento con dos unidades externas.", "Bus de datos de 16 bits y bus de direcciones de 20 bits."},
            {"¿Cuál es el propósito de los Puertos en el microprocesador?",
                    "Almacenar temporalmente los datos en curso.", "Servir como medios de comunicación con el mundo externo, con un número asignado a cada componente.", "Proteger el chip de daños por calor.", "Ejecutar la unidad de control.", "Servir como medios de comunicación con el mundo externo, con un número asignado a cada componente."},
            {"¿Cuál es la definición de Microprocesador (Procesador), según la ficha?",
                    "El encargado de la interfaz gráfica y el sonido.", "El componente que solo maneja el acceso a internet.", "Componente electrónico principal y más complejo; el \"cerebro\" de la computadora.", "La memoria que almacena las instrucciones de los programas.", "Componente electrónico principal y más complejo; el \"cerebro\" de la computadora."},
            {"El microprocesador 8088 se volvió más popular y barato debido a:",
                    "Su avanzada arquitectura de 32 bits.", "La eliminación de los registros internos.", "Su bus de datos más estrecho (8 bits).", "Su integración de caché L3.", "Su bus de datos más estrecho (8 bits)."},
            {"¿Qué arquitectura integra uno o más procesadores independientes en un solo chip para ejecutar tareas simultáneamente (multiprocesamiento)?",
                    "Arquitectura CISC.", "Arquitectura RISC.", "Arquitectura Multinúcleo.", "Arquitectura 8086.", "Arquitectura Multinúcleo."},
            {"¿Qué logro innovador se atribuye al procesador IBM Power 4 en el año 2000?",
                    "Ser el primer procesador RISC.", "Ser considerado un innovador en los procesadores multinúcleo.", "La introducción del bus de direcciones de 32 bits.", "La integración de la memoria RAM.", "Ser considerado un innovador en los procesadores multinúcleo."},
            {"¿Cuál es el nombre alternativo para una unidad que ejecuta datos y que fue usada en la CPU?",
                    "ALU.", "Unidad Microprocesadora (MPU).", "Unidad de Control (UC).", "Coprocesador.", "Unidad Microprocesadora (MPU)."},
            {"¿Qué procesador de Intel (anterior al 80386) fue limitado en su desarrollo, dando preferencia al 80386?",
                    "El 8086.", "El 8088.", "El 80286.", "El Pentium II", "El 80286."},
            {"El microprocesador accede a esta información para ejecutar instrucciones; es la parte fundamental del ordenador:",
                    "El Encapsulado.", "La Memoria (RAM).", "Los Puertos.", "La Memoria Caché L1.", "La Memoria (RAM)."}
    };

    public static String[][] preguntasNivel6 = {
            {"¿Cuál es el papel fundamental del Chipset en una computadora?",
                    "Almacenar temporalmente el sistema operativo.", "Controlar los ventiladores y la temperatura de la CPU.", "Controlar la comunicación entre el microprocesador, la memoria y otros componentes.", "Suministrar energía a la placa base y los periféricos.", "Controlar la comunicación entre el microprocesador, la memoria y otros componentes."},
            {"¿Qué componente del Chipset gestiona la RAM, los gráficos y la comunicación directa con el procesador?",
                    "Puente Sur (Southbridge)", "Controlador de I/O (ICH)", "Puente Norte (Northbridge)", "GMCH (Accelerated Hub)", "Puente Norte (Northbridge)"},
            {"¿Qué parte del Chipset es la que controla los puertos y conectores de entrada/salida de datos (E/S)?",
                    "Puente Sur (Southbridge)", "Puente Norte (Northbridge)", "Memoria Caché L2", "Controlador Gráfico Integrado", "Puente Sur (Southbridge)"},
            {"¿Por qué se afirma que un chipset de calidad es importante para maximizar el rendimiento del procesador?",
                    "Porque el chipset incluye el GPU de alta gama.", "Porque reemplaza por completo la función del Northbridge.", "Porque permite realizar actualizaciones al sistema y facilita tecnologías avanzadas.", "Porque es el único componente que no requiere refrigeración.", "Porque permite realizar actualizaciones al sistema y facilita tecnologías avanzadas."},
            {"¿Qué característica introdujeron los chipsets Intel 810 y 810E?",
                    "Soporte para configuraciones biprocesador.", "La arquitectura Accelerated Hub (GMCH y ICH).", "Compatibilidad con procesadores AMD K6−2 y K6−3.", "Buses de direcciones extendidas para cuatro Xeon.", "La arquitectura Accelerated Hub (GMCH y ICH)."},
            {"¿Qué chipset fue el primero diseñado para el Pentium II con un bus a 100 MHz?",
                    "VIA Apollo Pro Plus", "Intel 440BX", "ALI Aladdin V", "SiS 530", "Intel 440BX"},
            {"¿Qué tipo de sistemas fue diseñado para soportar el chipset Intel 450NX?",
                    "Sistemas de bajo costo con acelerador gráfico básico.", "Sistemas para AMD K6 con caché L2 integrada.", "Sistemas multiprocesador con hasta cuatro Xeon.", "Sistemas con bus a 66 MHz y sin gestión de energía.", "Sistemas multiprocesador con hasta cuatro Xeon."},
            {"¿Qué característica notable integró el chipset ALI Aladdin V?",
                    "Compatibilidad con procesadores AMD K6−2 y K6−3.", "Soporte para Pentium III XEON.", "Soportar hasta 256 MB de RAM y 2 MB de caché L2.", "Ser la plataforma de alto rendimiento para Xeon de 64 bits.", "Compatibilidad con procesadores AMD K6−2 y K6−3."},
            {"¿Cuál es la principal medida del rendimiento (desempeño) de una computadora?",
                    "La velocidad del reloj de la CPU en GHz.", "La cantidad de memoria RAM instalada.", "El tiempo de ejecución que tarda en completar tareas.", "El número de tareas que puede almacenar.", "El tiempo de ejecución que tarda en completar tareas."},
            {"¿Cuál fue un avance que ofreció el chipset Intel ®E8500?",
                    "Reemplazar el Northbridge tradicional.", "Soporte para procesadores Xeon de 64 bits y hasta cuatro vías.", "Integrar memoria caché L2.", "Soportar únicamente procesadores de 16 bits.", "Soporte para procesadores Xeon de 64 bits y hasta cuatro vías."},
            {"Los chipsets modernos logran ofrecer más funciones mientras tienen menos circuitos integrados al:",
                    "Usar únicamente el Puente Norte.", "Integrar múltiples funciones en pocos circuitos, simplificando el diseño de la placa base.", "Requerir siempre una tarjeta de expansión gráfica.", "Depender completamente de la Memoria RAM externa.", "Integrar múltiples funciones en pocos circuitos, simplificando el diseño de la placa base."},
            {"¿Cuál era un soporte incluido en el chipset VIA Apollo Pro Plus?",
                    "Soporte para configuraciones clúster con Xeon.", "Acelerador gráfico integrado (GMCH).", "Bus a 100 MHz, AGP, controladoras IDE y puertos USB estándar.", "Gestión de E/S de 64 bits.", "Bus a 100 MHz, AGP, controladoras IDE y puertos USB estándar."},
            {"¿Qué chipset soportaba hasta 2 MB de caché L2 y 256 MB de RAM, además de incluir un acelerador gráfico básico?",
                    "Intel 440BX", "ALI Aladdin V", "SiS 530", "VIA Apollo Pro Plus", "SiS 530"},
            {"¿Qué concepto se refiere al tiempo que tarda una computadora en completar tareas y es la principal medida del rendimiento?",
                    "Ancho de banda.", "Latencia de memoria.", "Tiempo de Ejecución.", "Frecuencia de Bus.", "Tiempo de Ejecución."},
            {"¿Por qué la placa base es esencial en los sistemas actuales?",
                    "Porque el chipset se eliminó de la arquitectura.", "Porque contiene solo las tarjetas de expansión.", "Porque conecta y comunica todos los componentes del ordenador.", "Porque el rendimiento no depende del chipset.", "Porque conecta y comunica todos los componentes del ordenador."}
    };

    public static String[][] preguntasExamenFinal = {

            {"¿Quiénes supervisaron la construcción del ENIAC?", "Von Neumann y Turing", "Mauchly y Eckert", "Jobs y Wozniak", "Hopper y Backus", "Mauchly y Eckert"},
            {"¿Qué año marca el inicio de la era de los computadores electrónicos?", "1943", "1946", "1950", "1958", "1946"},
            {"¿Qué registro contiene la dirección de memoria que se va a leer o escribir?", "IR", "MBR", "MAR", "IBR", "MAR"},
            {"¿Qué función realiza el MBR en el modelo IAS?", "Ejecuta instrucciones", "Almacena direcciones", "Sirve como buffer de datos", "Controla la salida", "Sirve como buffer de datos"},
            {"¿Qué empresa lanzó el computador 701 en 1953?", "Intel", "UNIVAC", "IBM", "DEC", "IBM"},
            {"¿Qué tipo de memoria usaba núcleos magnéticos?", "Memoria flash", "Memoria de anillos ferromagnéticos", "Memoria DRAM", "Memoria ROM", "Memoria de anillos ferromagnéticos"},
            {"¿Qué empresa fue fundada en 1957 durante la segunda generación?", "IBM", "DEC", "Intel", "UNIVAC", "DEC"},
            {"¿Qué registro almacena temporalmente una instrucción precargada?", "MAR", "IR", "IBR", "MBR", "IBR"},
            {"¿Qué modelo de acceso a memoria permite tiempos de acceso variables?", "UMA", "COMA", "NUMA", "RAM", "NUMA"},
            {"¿Qué microprocesador fue introducido por Intel en 1972?", "4004", "8008", "8086", "Pentium", "8008"},

            {"¿Cuál es la función principal de la unidad de control en la CPU?", "Almacenar datos", "Realizar operaciones lógicas", "Dirigir el funcionamiento del computador", "Traducir señales analógicas", "Dirigir el funcionamiento del computador"},
            {"¿Qué tipo de memoria guarda datos de forma indefinida?", "Caché", "RAM", "Memoria secundaria", "Registro", "Memoria secundaria"},
            {"¿Qué tipo de memoria es más cercana al procesador y más rápida?", "RAM", "ROM", "Caché L1", "Caché L3", "Caché L1"},
            {"¿Qué componente realiza operaciones como AND, OR y NOT?", "Unidad de control", "Registro", "ALU", "DMA", "ALU"},
            {"¿Qué tipo de entrada/salida permite que la CPU controle toda la operación?", "E/S por interrupciones", "E/S programada", "DMA", "E/S remota", "E/S programada"},
            {"¿Qué tipo de bus conecta la CPU con la RAM para definir direcciones?", "Bus de datos", "Bus de control", "Bus de direcciones", "Bus de periféricos", "Bus de direcciones"},
            {"¿Qué tipo de memoria está hecha de chips de silicio?", "Caché", "Semiconductora", "Magnética", "Óptica", "Semiconductora"},
            {"¿Qué componente permite la comunicación entre ALU, registros y unidad de control?", "Memoria secundaria", "Interconexiones", "Bus de datos", "DMA", "Interconexiones"},
            {"¿Qué tipo de acceso permite transferencias grandes de datos sin intervención directa de la CPU?", "E/S programada", "E/S por interrupciones", "DMA", "Registro", "DMA"},
            {"¿Qué tipo de bus puede transferir 2 o 4 bytes y conectar CPU, memoria y periféricos?", "Bus de direcciones", "Bus de control", "Bus de datos", "Bus de periféricos", "Bus de datos"},

            {"¿Qué nombre se le da al \"vocabulario\" de palabras del lenguaje que entiende la máquina?", "Pipeline", "Conjunto de instrucciones", "Operandos fuente", "Formato I", "Conjunto de instrucciones"},
            {"Una instrucción de máquina para una operación aritmética/lógica especifica un código de operación, uno o más operandos fuente y un(a):", "Campo función", "Offset", "Opcode", "Operando de destino", "Operando de destino"},
            {"En el contexto de las instrucciones tipo R, ¿para qué se utiliza el campo cantidad de corrimiento (sh)?", "Para almacenar el resultado.", "Para especificar un desplazamiento.", "En instrucciones que especifican una cantidad de corrimiento constante.", "Para indicar la dirección base.", "En instrucciones que especifican una cantidad de corrimiento constante."},
            {"¿Cuál es el tamaño, en bits, de las palabras completas que transfieren las instrucciones load y store?", "16 bits", "8 bits", "32 bits", "64 bits", "32 bits"},
            {"¿Cómo se conoce la instrucción que causa que la ejecución del programa proceda de la localidad cuya dirección numérica o simbólica se ofrece?", "Jump Register", "Jump simple", "Branch", "Load", "Jump simple"},
            {"¿Qué condición debe cumplir una constante para poder ser cargada en un registro mediante una sola instrucción add (usando zero)?", "Debe ser mayor de 32 bits.", "Debe ser representable en 16 bits o menos.", "Debe ser un número negativo.", "Debe estar almacenada en el registro rs.", "Debe ser representable en 16 bits o menos."},
            {"La técnica de Pipeline de instrucciones logra que las instrucciones se proceden de manera:", "Secuencial", "Exclusiva", "Simultánea", "Retrasada", "Simultánea"},
            {"¿Qué parte de una instrucción aritmética/lógica es un patrón de bits que define la acción?", "El operando de destino", "El operando fuente", "El Opcode", "El Offset", "El Opcode"},
            {"¿En qué registros operan las instrucciones register o tipo R?", "rd y zero", "rs y rt", "fn y sh", "rs y rd", "rs y rt"},
            {"El campo rt en una instrucción de formato I de tipo load o store se usa para especificar:", "El offset de la memoria.", "La dirección base.", "El registro fuente/destino de datos.", "La extensión del opcode.", "El registro fuente/destino de datos."},

            {"¿Cuál es el significado del acrónimo RISC en la arquitectura de conjunto de instrucciones?", "Robust Instruction System Complexity", "Random Instruction Set Component", "Reduced Instruction-Set Computer", "Register Integrated System Controller", "Reduced Instruction-Set Computer"},
            {"Para un programa escrito en ensamblador, ¿qué proceso utiliza un bus para transferir grandes bloques de datos directamente a/desde la memoria sin la intervención constante de la CPU?", "Interrupción de Software", "Bus de Control", "DMA (Acceso Directo a Memoria)", "Direccionamiento de Memoria", "DMA (Acceso Directo a Memoria)"},
            {"En el proceso de vectorización de interrupciones, ¿por cuánto se multiplica el operando de la instrucción para encontrar la entrada en la tabla de vectores?", "Por 2", "Por 16", "Por 32", "Por 4", "Por 4"},
            {"¿Cuál es la restricción clave para el uso de la instrucción (movimiento de datos)?", "No se puede mover de un registro a otro.", "No se pueden usar dos operandos de memoria.", "Ambos operandos deben tener tamaños diferentes.", "El registro no puede ser el destino.", "No se pueden usar dos operandos de memoria."},
            {"Si la instrucción utiliza un operando multiplicador de 16 bits (r/m16), ¿dónde se guarda el producto completo de 32 bits?", "EAX", "AL", "AX", "DX:AX", "DX:AX"},
            {"¿Qué interrupción de software proporciona servicios de MS-DOS, incluyendo funciones de entrada-salida y manejo de archivos?", "INT 10h", "INT 17h", "INT 1Ah", "INT 21h", "INT 21h"},
            {"En el Lenguaje Máquina, ¿cómo se denominan los datos o ubicaciones de memoria sobre los cuales se ejecutan las operaciones?", "Microoperaciones", "Comandos u Operandos", "Banderas de estado", "Opcode", "Comandos u Operandos"},
            {"¿Cuál de las siguientes no es una de las variantes de la instrucción permitidas (excluyendo registros de segmento)?", "MOV reg, reg", "MOV mem, imm", "MOV reg, imm", "MOV mem, mem", "MOV mem, mem"},
            {"¿Qué es un error común al usar la instrucción que puede llevar a un ciclo casi infinito?", "Inicializar el contador ECX con un valor muy grande.", "Inicializar el contador ECX en 0.", "No usar la instrucción JMP.", "Usar un registro diferente a CX o ECX.", "Inicializar el contador ECX en 0."},
            {"Las llamadas al sistema (System Calls) son la principal forma de interacción entre un programa en ensamblador y el SO para tareas como:", "Definir nuevos modelos de memoria.", "Convertir código ensamblador a código máquina.", "Lectura/Escritura de Archivos y Gestión de Procesos.", "Utilizar la instrucción .", "Lectura/Escritura de Archivos y Gestión de Procesos."},

            {"¿Cuál es la función principal del microprocesador en la computadora, según el texto narrativo?", "Almacenar permanentemente los datos del usuario.", "Suministrar energía a la placa base.", "Encargarse de la ejecución de programas, desde el sistema operativo hasta las aplicaciones del usuario.", "Servir como interfaz de red para la comunicación por internet.", "Encargarse de la ejecución de programas, desde el sistema operativo hasta las aplicaciones del usuario."},
            {"¿Qué tipo de operaciones lógicas están programadas en lenguaje de bajo nivel y son procesadas por el microprocesador?", "XOR, NOR, y NOT.", "AND, OR, y NOT.", "Shift y Rotate.", "Solamente operaciones aritméticas.", "AND, OR, y NOT."},
            {"¿Qué componente del microprocesador se compara con un número de teléfono para facilitar la comunicación con el mundo externo?", "Memoria Caché L1.", "Registros.", "Puertos.", "Coprocesador matemático.", "Puertos."},
            {"¿Qué característica diferenciaba al microprocesador 8088 del 8086 y lo hizo más popular y accesible?", "Funcionamiento con dos fuentes de alimentación.", "Un conjunto de registros de 32 bits.", "Un bus de datos más estrecho, de 8 bits.", "Bus de direcciones de 16 bits.", "Un bus de datos más estrecho, de 8 bits."},
            {"¿Qué logro se le atribuye al procesador IBM Power 4 en el año 2000?", "Ser el primero con caché L3.", "Ofrecer mejoras en cálculos de punto fijo.", "Ser considerado innovador en los procesadores multinúcleo.", "Introducir el bus de datos de 32 bits.", "Ser considerado innovador en los procesadores multinúcleo."},
            {"¿Qué caracteriza a la memoria caché L1 en comparación con L2 y L3, según el texto?", "Mayor capacidad que L2 y L3.", "Mayor lentitud que L2 y L3.", "Está integrada en el microprocesador.", "No se utiliza para acelerar operaciones.", "Está integrada en el microprocesador."},
            {"¿Cuál es la definición de un microprocesador multinúcleo?", "Un sistema con varias placas madre.", "Un chip que solo ejecuta tareas secuenciales.", "Aquel que integra uno o más procesadores independientes en un solo chip.", "Un procesador que se basa en la arquitectura CISC.", "Aquel que integra uno o más procesadores independientes en un solo chip."},
            {"¿Cuál era la principal limitación del procesador Pentium II (1997) que se menciona en el texto?", "Carecía de bus de datos.", "Carecía de caché de primer nivel (L1).", "Carecía de caché de segundo nivel (L2).", "Solo funcionaba con código de 8 bits.", "Carecía de caché de segundo nivel (L2)."},
            {"¿Qué arquitectura se caracteriza por un conjunto de instrucciones muy reducido, basado en estructuras simples, lo que resulta en una CPU de menor complejidad?", "CISC.", "RISC.", "8086.", "Pentium.", "RISC."},
            {"¿Cuál fue el principal enfoque de mejora en el procesador Pentium III XEON (1999) en comparación con los modelos anteriores?", "El control sobre el bus de direcciones de 20 bits.", "El rendimiento para computadoras de gama baja y portátiles.", "Mejoras con respecto a videos y fotos, especialmente para aplicaciones de video.", "La reducción del bus de datos a 8 bits para hacerlo más accesible.", "Mejoras con respecto a videos y fotos, especialmente para aplicaciones de video."},

            {"¿Qué tipo de componentes gestiona principalmente el Puente Norte (Northbridge)?", "La RAM, los gráficos y la comunicación entre los chipsets y el procesador.", "Los puertos USB y los conectores IDE UltraDMA.", "Solo el teclado y el ratón PS/2.", "Las buses de direcciones extendidas.", "La RAM, los gráficos y la comunicación entre los chipsets y el procesador."},
            {"¿Qué chipset fue ampliamente utilizado en placas base con procesadores Socket 7 a finales de los años 90?", "Intel 450NX", "VIA Apollo Pro Plus", "Intel 810", "Intel 440BX", "VIA Apollo Pro Plus"},
            {"¿Qué periféricos suele conectar directamente el Puente Sur (Southbridge) además de los puertos IDE?", "Los puertos USB, PCI y de audio.", "El controlador de memoria RAM.", "El bus frontal del procesador (FSB).", "La memoria caché L2.", "Los puertos USB, PCI y de audio."},
            {"¿Cuál es una de las razones por las que la importancia del chipset ha aumentado notablemente con el tiempo?", "La disminución de la complejidad del procesador.", "El aumento de la complejidad en procesadores, memorias y periféricos.", "La tendencia a eliminar los circuitos de control.", "La necesidad de usar buses a 66 MHz.", "El aumento de la complejidad en procesadores, memorias y periféricos."},
            {"¿Qué chipset fue diseñado específicamente para sistemas multiprocesador con hasta cuatro Xeon, permitiendo buses de direcciones extendidas?", "Intel 440BX", "Intel 810", "VIA Apollo Pro Plus", "Intel 450NX", "Intel 450NX"},
            {"¿Qué implica, para un administrador, que una computadora tenga un buen desempeño?", "Que ejecuta programas rápidamente.", "Que tiene el GMCH y el ICH.", "Que realiza más tareas en menos tiempo.", "Que permite configurar clústeres.", "Que realiza más tareas en menos tiempo."},
            {"¿Qué arquitectura introdujeron los chipsets Intel 810 y 810E?", "La arquitectura biprocesador.", "La arquitectura Accelerated Hub.", "La arquitectura de 64 bits para Xeon.", "La arquitectura Socket 7.", "La arquitectura Accelerated Hub."},
            {"¿Qué función de control realiza el Puente Sur (Southbridge)?", "La gestión de la memoria RAM del sistema.", "La comunicación entre el Northbridge y el procesador.", "Controla los puertos y conectores de entrada/salida de datos.", "Gestiona los gráficos del sistema.", "Controla los puertos y conectores de entrada/salida de datos."},
            {"¿Qué se integró en el ALI Aladdin V además de la memoria caché L2, controladoras IDE UltraDMA y puertos USB?", "Soporte para teclado y ratón PS/2.", "Un bus a 100 MHz.", "La gestión avanzada de energía ACPI.", "Soporte para hasta cuatro Xeon.", "Soporte para teclado y ratón PS/2."},
            {"¿Qué componente fue combinado con el controlador de memoria en un solo chip (GMCH) dentro de la arquitectura Accelerated Hub?", "El Puente Sur tradicional.", "El controlador IDE.", "El controlador gráfico.", "Los puertos USB.", "El controlador gráfico."}
    };

    public static String[][] getPreguntas(String nivel) {
        switch (nivel.toLowerCase()) {
            case "nivel1":
                return preguntasNivel1;
            case "nivel2":
                return preguntasNivel2;
            case "nivel3":
                return preguntasNivel3;
            case "nivel4":
                return preguntasNivel4;
            case "nivel5":
                return preguntasNivel5;
            case "nivel6":
                return preguntasNivel6;
            case "examen_final":
                return preguntasExamenFinal;
            default:
                return new String[0][0];
        }
    }
}

