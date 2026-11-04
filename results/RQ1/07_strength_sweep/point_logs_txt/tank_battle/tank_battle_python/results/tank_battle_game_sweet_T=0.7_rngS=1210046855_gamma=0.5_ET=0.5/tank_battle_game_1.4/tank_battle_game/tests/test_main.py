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
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)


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


def test_game_components_existence():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    tank = Tank((0.0, 0.0))
    projectile = Projectile((0.5, 0.5))
    
    # Test collision when objects are close enough
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)
    
    # Test collision when objects are far apart
    tank_far = Tank((0.0, 0.0))
    projectile_far = Projectile((2.0, 2.0))
    result_far = collision.detect(tank_far, projectile_far)
    assert isinstance(result_far, bool)


def test_state_update():
    """Test basic state update functionality."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    
    # Update state with different events
    state.update("projectile_hit")
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    state.update("tank_destroyed")
    updated_state = state.get_state()
    assert updated_state["health"] == 75
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # This test ensures that all the modules can be imported and used together
    try:
        # Import all modules
        from tank_battle_game.game import Game
        from tank_battle_game.tank import Tank
        from tank_battle_game.projectile import Projectile
        from tank_battle_game.collision import Collision
        from tank_battle_game.state import State
        
        # Create instances
        game = Game()
        tank = Tank()
        projectile = Projectile()
        collision = Collision()
        state = State()
        
        # Verify they are all properly instantiated
        assert isinstance(game, Game)
        assert isinstance(tank, Tank)
        assert isinstance(projectile, Projectile)
        assert isinstance(collision, Collision)
        assert isinstance(state, State)
        
        # Verify that the game can call methods on its components
        # These calls should not raise exceptions
        tank.move()
        tank.fire()
        projectile.move()
        projectile.interact()
        collision.detect(tank, projectile)
        state.update()
        
    except Exception as e:
        pytest.fail(f"Runtime wiring failed with exception: {e}")