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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can be initialized and has expected properties."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify initial position and direction
    assert tank.position == (10.0, 20.0)
    assert tank.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can be initialized and has expected properties."""
    projectile = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    
    # Verify initial position and velocity
    assert projectile.position == (5.0, 15.0)
    assert projectile.velocity == (2.0, 3.0)


def test_collision_detection():
    """Test the collision detection logic with simple cases."""
    collision = Collision()
    
    # Create tanks and projectiles at known positions
    tank1 = Tank(position=(0.0, 0.0))
    projectile1 = Projectile(position=(0.5, 0.5))
    
    # Test collision (should be True due to proximity)
    result = collision.detect(tank1, projectile1)
    assert result is True
    
    # Test no collision (should be False due to distance)
    tank2 = Tank(position=(0.0, 0.0))
    projectile2 = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank2, projectile2)
    assert result is False


def test_game_state_management():
    """Test that the State class can manage game state properly."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    
    # Test setting custom state
    custom_state = {
        "score": 100,
        "health": 75,
        "level": 2,
        "game_over": True
    }
    state.set_state(custom_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state == custom_state
    
    # Test invalid state values are corrected
    invalid_state = {
        "score": -10,
        "health": 150,
        "level": 0,
        "game_over": False
    }
    state.set_state(invalid_state)
    
    validated_state = state.get_state()
    assert validated_state["score"] == 0  # Should be clamped to 0
    assert validated_state["health"] == 100  # Should be clamped to 100
    assert validated_state["level"] == 1  # Should be set to 1


def test_game_run_method():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    
    # This test ensures the method doesn't crash
    # Actual behavior testing is done through component-specific tests
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and called."""
    # Import the main function
    from Main import main
    
    # Call the main function (this should not raise an exception)
    try:
        result = main()
        assert result == "Game started successfully"
    except Exception:
        pytest.fail("Main.main() raised an exception")