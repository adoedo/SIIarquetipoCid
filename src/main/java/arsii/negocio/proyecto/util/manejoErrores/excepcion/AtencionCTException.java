package arsii.negocio.proyecto.util.manejoErrores.excepcion;


public class AtencionCTException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	public AtencionCTException(final String message) {
		super(message);
	}
	public AtencionCTException(final String message, final Throwable e) {
		super(message, e);
	}
}

