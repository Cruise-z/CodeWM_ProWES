"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It ensures that all the modules
can be imported and work together correctly.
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
    assert hasattr(tank, '_direction')


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert hasattr(projectile, '_x')
    assert hasattr(projectile, '_y')
    assert hasattr(projectile, '_direction')
    assert hasattr(projectile, '_speed')


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert hasattr(state, '_game_data')
    expected_keys = {"score", "round", "game_over", "winner"}
    assert expected_keys.issubset(state._game_data.keys())


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=0.0, y=0.0)
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move(distance=1.0)
    
    # Check that position changed
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    
    # Check that firing returns a confirmation message
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move(distance=1.0)
    
    # Check that position changed
    assert projectile._x > initial_x
    assert projectile._y > initial_y


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile()
    result = projectile.interact()
    
    # Check that interaction returns a confirmation message
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that Collision can detect simple collisions."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is False


def test_state_updates():
    """Test that State can update game state correctly."""
    state = State()
    
    # Initially, score should be 0
    assert state.get_score() == 0
    
    # Update with collision detected
    state.update(collision_detected=True)
    assert state.get_score() == 10
    
    # Update with projectile fired
    state.update(projectile_fired=True)
    assert state.get_round() == 2
    
    # Update with tank moved
    state.update(tank_moved=True)
    assert state._game_data["last_action"] == "tank_moved"


def test_game_run_integration():
    """Test that the Game can run without errors (integration test)."""
    game = Game()
    
    # This should not raise any exceptions
    # Note: This test doesn't actually verify game logic, just that
    # components can be called together without crashing
    try:
        # Call the methods that would normally be called in the game loop
        game._tank.move()
        game._tank.fire()
        game._projectile.move()
        game._projectile.interact()
        game._collision.detect((0.0, 0.0), (0.5, 0.5))
        game._state.update()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game integration test failed with exception: {e}")


def test_state_reset():
    """Test that State can be reset to initial values."""
    state = State()
    
    # Modify some state
    state.update(collision_detected=True)
    assert state.get_score() == 10
    
    # Reset the state
    state.reset()
    
    # Check that state is back to initial values
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None


def test_state_game_over_conditions():
    """Test that State properly sets game over conditions."""
    state = State()
    
    # Set score high enough to trigger game over
    state._game_data["score"] = 100
    
    # Update state to trigger game over check
    state.update()
    
    # Check that game over was set
    assert state.is_game_over() is True
    assert state.get_winner() == "Player"