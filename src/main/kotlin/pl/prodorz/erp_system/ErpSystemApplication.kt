package pl.prodorz.erp_system

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ErpSystemApplication

fun main(args: Array<String>) {
	runApplication<ErpSystemApplication>(*args)
}


//// W Twoim widoku Vaadin:
//grid.addComponentColumn { order ->
//    val progress = ProgressBar()
//    progress.value = order.getProgress() / 100
//    progress
//}.setHeader("Postęp Zlecenia") postęp Zlecenia!