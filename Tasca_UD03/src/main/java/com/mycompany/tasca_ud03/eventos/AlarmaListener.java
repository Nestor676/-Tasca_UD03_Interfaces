/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.tasca_ud03.eventos;

import java.util.EventListener;

/**
 *
 * @author Alumne
 */
public interface AlarmaListener extends EventListener{
    void alarmaActivada(AlarmaEvent evento);
}
