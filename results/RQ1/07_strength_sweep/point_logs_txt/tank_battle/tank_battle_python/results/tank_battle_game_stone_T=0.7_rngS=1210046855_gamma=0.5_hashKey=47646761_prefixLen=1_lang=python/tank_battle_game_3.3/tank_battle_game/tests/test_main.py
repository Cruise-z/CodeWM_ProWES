"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This test ensures that all required components are correctly instantiated
    when creating a new Game object.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test verifies the basic movement functionality of the Tank class.
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Verify that position has changed
    assert tank._x_position == initial_x + 1
    assert tank._y_position == initial_y + 1


def test_tank_firing():
    """
    Test that the Tank class can fire properly.
    
    This test verifies the basic firing functionality of the Tank class.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify initial firing state
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Verify that firing state is updated
    assert tank._is_firing is True


def test_projectile_movement():
    """
    Test that the Projectile class can move properly.
    
    This test verifies the basic movement functionality of the Projectile class.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Move the projectile
    projectile.move()
    
    # Verify that position has changed
    assert projectile._x_position == initial_x + 2
    assert projectile._y_position == initial_y + 2


def test_projectile_interaction():
    """
    Test that the Projectile class can interact properly.
    
    This test verifies the basic interaction functionality of the Projectile class.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify initial active state
    assert projectile._is_active is False
    
    # Set projectile as active
    projectile._is_active = True
    
    # Interact with the projectile
    projectile.interact()
    
    # Verify that projectile is deactivated
    assert projectile._is_active is False


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This test verifies the basic collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call detect method
    result = collision.detect()
    
    # Verify result (should return False according to current implementation)
    assert result is False


def test_game_state_update():
    """
    Test that the State class can update game state properly.
    
    This test verifies the basic state update functionality.
    """
    # Create a state manager instance
    state = State()
    
    # Store initial values
    initial_score = state._score
    initial_round = state._round
    initial_game_over = state._game_over
    
    # Update the state
    state.update()
    
    # Verify that score has increased
    assert state._score == initial_score + 10
    
    # Verify that round hasn't changed yet (since score < 50)
    assert state._round == initial_round
    
    # Verify that game over is still False
    assert state._game_over == initial_game_over


def test_game_run():
    """
    Test that the Game class can run without errors.
    
    This test verifies the basic runtime wiring by calling the run method.
    """
    # Create a game instance
    game = Game()
    
    # Call run method (should not raise any exceptions)
    result = game.run()
    
    # Verify that the method returns expected string
    assert result == "Game is running"