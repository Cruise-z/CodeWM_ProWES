"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test verifies the basic runtime wiring by ensuring all core
    components can be imported and instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of game components
    game = Game()
    assert game is not None
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """
    Test one small core rule functionality.
    
    This test verifies a basic rule: when a projectile moves, 
    its position should update.
    """
    # Create a projectile
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Set some velocity
    projectile._x_velocity = 5.0
    projectile._y_velocity = 3.0
    projectile._active = True
    
    # Move the projectile
    projectile.move()
    
    # Verify position updated
    assert projectile._x_position == initial_x + projectile._x_velocity
    assert projectile._y_position == initial_y + projectile._y_velocity


def test_game_run_method():
    """
    Test that the game run method executes without error.
    
    This test ensures that the main game loop can execute
    without throwing exceptions.
    """
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_collision_detection_returns_bool():
    """
    Test that collision detection returns a boolean value.
    
    This test verifies that the collision detection system
    adheres to its interface contract.
    """
    collision = Collision()
    
    # The detect method should return a boolean
    result = collision.detect()
    
    assert isinstance(result, bool)


def test_state_update_modifies_state():
    """
    Test that state updates modify the internal state.
    
    This test verifies that the state management system
    properly updates game state variables.
    """
    state = State()
    
    # Store initial values
    initial_score = state._score
    initial_round = state._round_number
    
    # Update state
    state.update()
    
    # Verify state was modified
    assert state._score == initial_score + 10
    assert state._round_number == initial_round  # Round doesn't change with low score
    
    # Trigger round progression
    state._score = 100
    state.update()
    
    assert state._round_number == initial_round + 1
    assert state._score == 0  # Score resets after round
    
    # Trigger game over
    state._round_number = 6
    state.update()
    
    assert state._game_over is True
    assert state._winner == "Player"