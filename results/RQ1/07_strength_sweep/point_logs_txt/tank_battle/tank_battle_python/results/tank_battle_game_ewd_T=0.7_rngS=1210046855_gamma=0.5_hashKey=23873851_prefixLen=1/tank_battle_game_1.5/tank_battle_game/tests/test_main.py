"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows through the system as expected.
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
    assert hasattr(tank, '_x')
    assert hasattr(tank, '_y')


def test_tank_initialization_with_position():
    """Test that the Tank class can be initialized with custom position."""
    tank = Tank(x=10.0, y=20.0)
    assert tank._x == 10.0
    assert tank._y == 20.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert hasattr(projectile, '_x')
    assert hasattr(projectile, '_y')
    assert hasattr(projectile, '_velocity_x')
    assert hasattr(projectile, '_velocity_y')


def test_projectile_initialization_with_values():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(x=5.0, y=15.0, velocity_x=2.0, velocity_y=3.0)
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._velocity_x == 2.0
    assert projectile._velocity_y == 3.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert hasattr(state, '_score')
    assert hasattr(state, '_round_number')
    assert hasattr(state, '_game_over')


def test_state_initialization_with_values():
    """Test that the State class can be initialized with custom values."""
    state = State(score=100, round_number=5)
    assert state._score == 100
    assert state._round_number == 5


def test_tank_movement():
    """Test that the Tank can move properly."""
    tank = Tank(x=0.0, y=0.0)
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move(dx=5.0, dy=3.0)
    
    assert tank._x == initial_x + 5.0
    assert tank._y == initial_y + 3.0


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move properly."""
    projectile = Projectile(x=0.0, y=0.0, velocity_x=2.0, velocity_y=3.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move()
    
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 3.0


def test_projectile_interaction():
    """Test that the Projectile can interact with the environment."""
    projectile = Projectile()
    result = projectile.interact()
    assert result == "Projectile interacted with environment"


def test_collision_detection_simple():
    """Test basic collision detection between tank and projectile."""
    collision = Collision()
    
    # Tanks and projectiles at same position should collide
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True


def test_collision_detection_with_distance():
    """Test collision detection when objects are close but not touching."""
    collision = Collision()
    
    # Objects at distance 1.5 with radii 1.0 and 0.5 should not collide
    tank_pos = (0.0, 0.0)
    proj_pos = (1.5, 0.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_collision_detection_with_touching():
    """Test collision detection when objects are touching."""
    collision = Collision()
    
    # Objects at distance 1.5 with radii 1.0 and 0.5 should collide
    tank_pos = (0.0, 0.0)
    proj_pos = (1.5, 0.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True


def test_state_update_with_collision():
    """Test that the State updates correctly when a collision is detected."""
    state = State(score=0, round_number=1)
    
    # Update with collision detected
    result = state.update(collision_detected=True)
    
    assert result["score"] == 10
    assert result["round_number"] == 2
    assert result["game_over"] is False


def test_state_update_without_collision():
    """Test that the State updates correctly when no collision is detected."""
    state = State(score=50, round_number=3)
    
    # Update without collision
    result = state.update(collision_detected=False)
    
    assert result["score"] == 50
    assert result["round_number"] == 4
    assert result["game_over"] is False


def test_get_state():
    """Test that the State returns the correct current state."""
    state = State(score=100, round_number=5)
    
    result = state.get_state()
    
    assert result["score"] == 100
    assert result["round_number"] == 5
    assert result["game_over"] is False


def test_set_game_over():
    """Test that the State can set the game over status."""
    state = State()
    
    # Initially not game over
    assert state.get_state()["game_over"] is False
    
    # Set game over
    state.set_game_over(True)
    
    # Should be game over now
    assert state.get_state()["game_over"] is True


def test_reset_state():
    """Test that the State can be reset to initial values."""
    state = State(score=100, round_number=5)
    state.set_game_over(True)
    
    # Verify state before reset
    assert state.get_state()["score"] == 100
    assert state.get_state()["round_number"] == 5
    assert state.get_state()["game_over"] is True
    
    # Reset state
    state.reset()
    
    # Verify state after reset
    assert state.get_state()["score"] == 0
    assert state.get_state()["round_number"] == 1
    assert state.get_state()["game_over"] is False


def test_game_run_integration():
    """Integration test that verifies the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")