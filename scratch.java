import com.github.therapi.runtimejavadoc.*;
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class scratch {
    public static void main(String[] args) throws Exception {
        ClassJavadoc c = RuntimeJavadoc.getJavadoc("com.surge.server.modules.system.controller.UserController");
        if (c == null) {
            System.out.println("No class javadoc found");
            return;
        }
        for (MethodJavadoc m : c.getMethods()) {
            System.out.println("Method: " + m.getName());
            System.out.println("Comment toString(): " + m.getComment().toString());
            System.out.println("CommentFormatter: " + new CommentFormatter().format(m.getComment()));
        }
    }
}
