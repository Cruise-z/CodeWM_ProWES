"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are created
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game loop executed successfully"


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    
    # Verify default position and direction
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    
    # Verify default position and velocity
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    collision = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_update():
    """Test that the State class updates correctly."""
    state = State()
    
    # Initial state values
    assert state._game_data["score"] == 0
    assert state._game_data["health"] == 100
    assert state._game_data["round"] == 1
    assert state._game_data["is_game_over"] is False
    
    # Update state
    state.update()
    
    # After update, score should increase and round should increment
    assert state._game_data["score"] == 10
    assert state._game_data["round"] == 2
    assert state._game_data["is_game_over"] is False


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # This test ensures that all modules work together as expected
    # Import all modules to verify they don't have circular dependencies
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that the game can run
    result = game.run()
    assert result == "Game loop executed successfully"