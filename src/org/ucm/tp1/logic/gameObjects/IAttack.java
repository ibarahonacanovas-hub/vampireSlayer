package org.ucm.tp1.logic.gameObjects;

public interface IAttack {
	void attack();
	default boolean receiveSlayerAttack(int damage) {return false;};
	default boolean receiveVampireAttack(int damage) {return false;};
	default boolean receiveExplosiveVampireAttack(int damage) {return false;};
	default void receiveGarlicAttack(int valx) {};
	default void receiveLightAttack() {};
	}

