"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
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


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank(x=0.0, y=0.0)
    original_x = tank._x
    original_y = tank._y
    
    tank.move(distance=2.0)
    
    # Check that tank moved
    assert tank._x > original_x
    assert tank._y > original_y


def test_tank_firing():
    """Test that the Tank can fire without errors."""
    tank = Tank()
    result = tank.fire()
    
    # Check that firing returns expected result
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile(x=0.0, y=0.0)
    original_x = projectile._x
    original_y = projectile._y
    
    projectile.move(distance=2.0)
    
    # Check that projectile moved
    assert projectile._x > original_x
    assert projectile._y > original_y


def test_projectile_interaction():
    """Test that the Projectile can interact without errors."""
    projectile = Projectile()
    result = projectile.interact()
    
    # Check that interaction returns expected result
    assert result == "Projectile interacting with environment"


def test_collision_detection():
    """Test that Collision can detect collisions between tank and projectile."""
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


def test_state_update():
    """Test that State can update game state without errors."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state
    state.update()
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 0  # No changes yet
    assert updated_state["health"] == 100
    assert updated_state["level"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # This test mainly ensures that all components can work together
    # without throwing exceptions during the run method execution
    try:
        # We don't actually call run() since it would enter an infinite loop
        # Instead we verify that all required components exist and can be accessed
        assert game._tank is not None
        assert game._projectile is not None
        assert game._collision is not None
        assert game._state is not None
        assert isinstance(game._tank, Tank)
        assert isinstance(game._projectile, Projectile)
        assert isinstance(game._collision, Collision)
        assert isinstance(game._state, State)
    except Exception as e:
        pytest.fail(f"Game initialization or component access failed: {e}")


def test_main_function_exists():
    """Test that the main function exists and can be imported."""
    from Main import main
    
    # Verify main function exists and can be called
    try:
        result = main()
        assert result == "Game started successfully"
    except Exception as e:
        pytest.fail(f"Main function failed: {e}")