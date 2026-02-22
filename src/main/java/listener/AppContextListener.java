package listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.h2.tools.Server;
import util.HibernateUtil;


@WebListener
public class AppContextListener implements ServletContextListener {
    private Server h2Server;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        HibernateUtil.init();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HibernateUtil.shutdown();
    }
}
