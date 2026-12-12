package rv32soc

import chisel3._
import chisel3.util._


class CounterIO(width: Int) extends Bundle {
  val en  = Input(Bool())
  val clr = Input(Bool())
  val out = Output(UInt(width.W))
}

class Counter(width: Int = 8) extends Module {
    val io = IO(new CounterIO(width))
    val cnt_q = RegInit(0.U(width.W))
    val cnt_d = WireDefault(cnt_q)
    
    when(io.clr){
        cnt_d := 0.U
    }.elsewhen(io.en){
        cnt_d := cnt_q + 1.U
    }

    cnt_q := cnt_d
    io.out := cnt_q
}