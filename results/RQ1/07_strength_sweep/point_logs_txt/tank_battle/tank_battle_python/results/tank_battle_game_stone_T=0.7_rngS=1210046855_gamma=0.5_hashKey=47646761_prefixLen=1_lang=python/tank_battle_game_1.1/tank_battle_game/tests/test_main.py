"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It ensures that the game components
can be imported and instantiated correctly, and that the core game loop
functions as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This test verifies that all required components can be instantiated
    and that the Game object can be created successfully.
    """
    # Create a Game instance
    game = Game()
    
    # Verify that all components were properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This test ensures that the main game loop can be executed
    and returns the expected result.
    """
    # Create a Game instance
    game = Game()
    
    # Execute the run method
    result = game.run()
    
    # Verify that the method returns the expected string
    assert result == "Game is running"


def test_tank_movement():
    """
    Test that the Tank class can move without errors.
    
    This test verifies that the tank's move method executes
    and updates the tank's position correctly.
    """
    # Create a Tank instance
    tank = Tank()
    
    # Store the initial position
    initial_position = tank._position
    
    # Execute the move method
    tank.move()
    
    # Verify that the position was updated
    assert tank._position != initial_position
    assert tank._position == (1, 1)


def test_tank_firing():
    """
    Test that the Tank class can fire without errors.
    
    This test verifies that the tank's fire method executes
    and updates the firing state correctly.
    """
    # Create a Tank instance
    tank = Tank()
    
    # Verify initial firing state
    assert tank._is_firing is False
    
    # Execute the fire method
    tank.fire()
    
    # Verify that the firing state was updated
    assert tank._is_firing is True


def test_projectile_movement():
    """
    Test that the Projectile class can move without errors.
    
    This test verifies that the projectile's move method executes
    and updates the projectile's position correctly when active.
    """
    # Create a Projectile instance
    projectile = Projectile()
    
    # Store the initial position
    initial_position = projectile._position
    
    # Activate the projectile
    projectile.activate()
    
    # Execute the move method
    projectile.move()
    
    # Verify that the position was updated
    assert projectile._position != initial_position
    assert projectile._position == (2, 2)


def test_collision_detection():
    """
    Test that the Collision class can detect collisions without errors.
    
    This test verifies that the collision detection method executes
    and returns the expected boolean value.
    """
    # Create a Collision instance
    collision = Collision()
    
    # Execute the detect method
    result = collision.detect()
    
    # Verify that the method returns a boolean
    assert isinstance(result, bool)


def test_state_management():
    """
    Test that the State class can manage game state without errors.
    
    This test verifies that the state management methods execute
    and update the game state correctly.
    """
    # Create a State instance
    state = State()
    
    # Verify initial state values
    assert state.get_score() == 0
    assert state.get_lives() == 3
    assert state.is_game_over() is False
    assert state.get_level() == 1
    
    # Update the score
    state.add_score(10)
    assert state.get_score() == 10
    
    # Reduce lives
    state.reduce_lives()
    assert state.get_lives() == 2
    
    # Set game over
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Get full state
    game_state = state.get_state()
    assert isinstance(game_state, dict)
    assert game_state["score"] == 10
    assert game_state["lives"] == 2
    assert game_state["game_over"] is True
    assert game_state["level"] == 1