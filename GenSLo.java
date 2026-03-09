
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import static org.objectweb.asm.Opcodes.*;
import java.io.FileOutputStream;

public class GenSLo {
    public static void main(String[] args) throws Exception {
       
   	 ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "SLo", null, "java/lang/Object", null);

        //Create the class
		{
			MethodVisitor mv=cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
			mv.visitCode();
			mv.visitVarInsn(ALOAD, 0); //load the first local variable: this
			mv.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V",false);
			mv.visitInsn(RETURN);
			mv.visitMaxs(0,0);
			mv.visitEnd();
		}
		MethodVisitor mv =cw.visitMethod(ACC_PUBLIC+ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
       mv.visitCode();

     //Subtract Long
        mv.visitLdcInsn(100L);               
        mv.visitLdcInsn(45L);                
        mv.visitInsn(Opcodes.LSUB);          
        mv.visitVarInsn(Opcodes.LSTORE, 1);  

        //Subtract Double
        mv.visitLdcInsn(10.5);               
        mv.visitLdcInsn(5.2);                
        mv.visitInsn(Opcodes.DSUB);          
        mv.visitVarInsn(Opcodes.DSTORE, 3);  

        // Print Double
        mv.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(Opcodes.LLOAD, 1);   
        mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(J)V", false);

        //Print Long
        mv.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(Opcodes.DLOAD, 3);   
        mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(D)V", false);

        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0); 
        mv.visitEnd();

        cw.visitEnd();

        //Save bytecode to .class file
        byte[] b = cw.toByteArray();
        try (FileOutputStream fos = new FileOutputStream("SLo.class")) {
            fos.write(b);
        }
        System.out.println("SLo.class generated successfully");
    }
}