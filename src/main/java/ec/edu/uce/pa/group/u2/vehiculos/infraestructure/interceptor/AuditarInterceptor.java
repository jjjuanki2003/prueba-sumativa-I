package ec.edu.uce.pa.group.u2.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.group.u2.vehiculos.domain.model.Auditoria;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {

    public Object auditar(InvocationContext context) throws Exception {
        
        String nombreMetodo = context.getMethod().getName();
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();
        
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setDuracionEjecucion((int) (fin - inicio));
        auditoria.setFechaEjecucion(LocalDateTime.now());

        return resultado;

    }

}
