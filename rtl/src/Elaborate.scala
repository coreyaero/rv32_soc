package rv32soc

import circt.stage.ChiselStage

object Elaborate extends App {
    ChiselStage.emitSystemVerilogFile(
        new Counter(8),
        Array("--target-dir", "../build/vsrc"),
        Array("--default-layer-specialization=enable")
    )
    new java.io.File("../build/vsrc/filelist.f").delete()
}