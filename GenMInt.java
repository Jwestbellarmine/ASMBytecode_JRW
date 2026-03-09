import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import static org.objectweb.asm.Opcodes.*;
import java.io.FileOutputStream;

public class GenMInt {
    public static void main(String[] args) throws Exception {
    	
   	 ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "MInt", null, "java/lang/Object", null);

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

        //Multiply Int
        mv.visitInsn(Opcodes.ICONST_3);      
        mv.visitInsn(Opcodes.ICONST_4);      
        mv.visitInsn(Opcodes.IMUL);          
        mv.visitVarInsn(Opcodes.ISTORE, 1);  

        //Multiply Double
        mv.visitLdcInsn(5.5);                
        mv.visitLdcInsn(2.0);               
        mv.visitInsn(Opcodes.DMUL);          
        mv.visitVarInsn(Opcodes.DSTORE, 2);  

        //Print Int
        mv.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(Opcodes.ILOAD, 1);   
        mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(I)V", false);

        //Print Double
        mv.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitVarInsn(Opcodes.DLOAD, 2);   
        mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(D)V", false);

        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0); 
        mv.visitEnd();

        cw.visitEnd();

        //Save bytecode to .class file
        byte[] b = cw.toByteArray();
        try (FileOutputStream fos = new FileOutputStream("MInt.class")) {
            fos.write(b);
        }
        System.out.println("MInt.class generated successfully");
    }
}