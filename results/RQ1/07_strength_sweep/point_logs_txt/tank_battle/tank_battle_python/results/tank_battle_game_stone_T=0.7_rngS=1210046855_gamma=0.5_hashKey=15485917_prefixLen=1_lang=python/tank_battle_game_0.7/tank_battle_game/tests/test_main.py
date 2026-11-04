"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state._game_state == expected_state


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    collision = Collision()
    
    # Test case where no collision occurs
    tank_pos = (0.0, 0.0)
    projectile_positions = [(2.0, 2.0), (3.0, 3.0)]
    result = collision.detect(tank_pos, projectile_positions)
    assert result is False
    
    # Test case where collision occurs
    projectile_positions = [(0.5, 0.5), (2.0, 2.0)]
    result = collision.detect(tank_pos, projectile_positions)
    assert result is True


def test_state_update():
    """Test that the State.update() method correctly updates game state."""
    state = State()
    
    # Store initial state
    initial_state = state._game_state.copy()
    
    # Update state
    state.update()
    
    # Check that round was incremented
    assert state._game_state["round"] == initial_state["round"] + 1
    
    # Check that score was incremented
    assert state._game_state["score"] == initial_state["score"] + 10
    
    # Check that game is not over yet
    assert state._game_state["game_over"] == initial_state["game_over"]
    assert state._game_state["winner"] == initial_state["winner"]


def test_full_game_integration():
    """Test integration of all components in a basic game flow."""
    # Create all components
    tank = Tank((1.0, 1.0), 45.0)
    projectile = Projectile((2.0, 2.0), (1.0, 1.0))
    collision = Collision()
    state = State()
    
    # Verify individual components work
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    
    # Test collision detection
    collision_result = collision.detect(tank._position, [projectile._position])
    assert isinstance(collision_result, bool)
    
    # Test state update
    state.update()
    
    # Create game instance and run
    game = Game()
    result = game.run()
    assert result == "Game is running"