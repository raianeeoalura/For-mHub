package br.alura.ForumHub.infra.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import br.alura.ForumHub.application.usecase.UseCase;

@Configuration
@ComponentScan(basePackages = "br.alura.ForumHub.application.usecase", includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = UseCase.class))
public class UseCaseConfiguration {

}
