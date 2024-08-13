/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

 package cafe.omada.client.command.commands;

 import cafe.omada.client.command.Command;
 
 public class BindCmd extends Command {
 
     public BindCmd() {
         super("Bind", "binds a module to a key.", "bind", "b");
     }
 
 
     @Override
     public void onCommand(String[] args, String command) {
         /* Command code here. */
     }
 }
 