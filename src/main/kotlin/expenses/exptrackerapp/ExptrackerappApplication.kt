package expenses.exptrackerapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import expenses.exptrackerapp.controller.*
import org.springframework.context.annotation.ComponentScan

@SpringBootApplication
@ComponentScan(basePackages = ["expenses.exptrackerapp.controller"])
class ExptrackerappApplication

fun main(args: Array<String>) {
	runApplication<ExptrackerappApplication>(*args)
}
