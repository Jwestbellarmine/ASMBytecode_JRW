
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import static org.objectweb.asm.Opcodes.*;
import java.io.FileOutputStream;
import org.objectweb.asm.Label;

public class GenPrGT {
    public static void main(String[] args) throws Exception {
        
    	 ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
 		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "PrGT", null, "java/lang/Object", null);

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

     //Compare Int
     mv.visitIntInsn(Opcodes.BIPUSH, 15); 
     mv.visitVarInsn(Opcodes.ISTORE, 1);  
     mv.visitIntInsn(Opcodes.BIPUSH, 42); 
     mv.visitVarInsn(Opcodes.ISTORE, 2);  

     mv.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");

     mv.visitVarInsn(Opcodes.ILOAD, 1);
     mv.visitVarInsn(Opcodes.ILOAD, 2);

     Label var1IsGreaterOrEqual = new Label();
     Label printResult = new Label();

     mv.visitJumpInsn(Opcodes.IF_ICMPGE, var1IsGreaterOrEqual);

     mv.visitVarInsn(Opcodes.ILOAD, 2); 
     mv.visitJumpInsn(Opcodes.GOTO, printResult); 

     mv.visitLabel(var1IsGreaterOrEqual); 
     mv.visitVarInsn(Opcodes.ILOAD, 1);   
    
     mv.visitLabel(printResult); 
     mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(I)V", false);
     
        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();

        cw.visitEnd();

        //Save bytecode to .class file
        byte[] b = cw.toByteArray();
        try (FileOutputStream fos = new FileOutputStream("PrGT.class")) {
            fos.write(b);
        }
        System.out.println("PrGT.class generated successfully");
    }
}