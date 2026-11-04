"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows as expected.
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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._direction == 0.0


def test_tank_initialization_with_parameters():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._direction == 0.0


def test_projectile_initialization_with_parameters():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(x=5.0, y=15.0, direction=90.0)
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert state._score == 0
    assert state._round_number == 1
    assert state._game_over is False


def test_state_initialization_with_parameters():
    """Test that the State class can be initialized with custom values."""
    state = State(score=100, round_number=5)
    assert state._score == 100
    assert state._round_number == 5
    assert state._game_over is False


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(x=0.0, y=0.0)
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move(distance=2.0)
    
    # Check that the tank moved
    assert tank._x == initial_x + 2.0 * 0.1
    assert tank._y == initial_y + 2.0 * 0.1


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move correctly."""
    projectile = Projectile(x=0.0, y=0.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move(distance=3.0)
    
    # Check that the projectile moved
    assert projectile._x == initial_x + 3.0 * 0.2
    assert projectile._y == initial_y + 3.0 * 0.2


def test_projectile_interaction():
    """Test that the Projectile can interact with the environment."""
    projectile = Projectile()
    result = projectile.interact()
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_update_with_collision():
    """Test that the State updates correctly when a collision is detected."""
    state = State(score=50, round_number=3)
    updated_state = state.update(collision_detected=True)
    
    assert updated_state["score"] == 60  # 50 + 10 points
    assert updated_state["round_number"] == 4  # incremented
    assert updated_state["game_over"] is False  # not over yet


def test_state_update_without_collision():
    """Test that the State updates correctly when no collision is detected."""
    state = State(score=50, round_number=3)
    updated_state = state.update(collision_detected=False, projectile_fired=True)
    
    assert updated_state["score"] == 50  # no change
    assert updated_state["round_number"] == 4  # incremented
    assert updated_state["game_over"] is False  # not over yet


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    # This test mainly ensures that all components can be called in sequence
    # without throwing exceptions. The actual behavior is tested in other tests.
    try:
        game.run()
        assert True  # If we reach here, no exception was thrown
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_game_state_reset():
    """Test that the State can be reset to initial values."""
    state = State(score=100, round_number=5)
    state._game_over = True
    
    state.reset()
    
    assert state._score == 0
    assert state._round_number == 1
    assert state._game_over is False


def test_get_state():
    """Test that the State returns the correct current state."""
    state = State(score=75, round_number=2)
    current_state = state.get_state()
    
    assert current_state["score"] == 75
    assert current_state["round_number"] == 2
    assert current_state["game_over"] is False