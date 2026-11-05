"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the protocol requirements.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that Tank can be created and has expected properties."""
    # Test default initialization
    tank = Tank()
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0
    
    # Test custom initialization
    tank_custom = Tank(position=(5.0, 10.0))
    assert tank_custom.position == (5.0, 10.0)
    
    # Test direction setter
    tank.direction = 45.0
    assert tank.direction == 45.0


def test_projectile_movement():
    """Test that Projectile can be created and has expected properties."""
    # Test default initialization
    projectile = Projectile()
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)
    
    # Test custom initialization
    projectile_custom = Projectile(
        position=(1.0, 2.0),
        velocity=(3.0, 4.0)
    )
    assert projectile_custom.position == (1.0, 2.0)
    assert projectile_custom.velocity == (3.0, 4.0)
    
    # Test velocity setter
    projectile.velocity = (5.0, 6.0)
    assert projectile.velocity == (5.0, 6.0)


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision detection (should be True due to threshold)
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test with no collision
    tank_far = Tank(position=(0.0, 0.0))
    projectile_far = Projectile(position=(2.0, 2.0))
    result_no_collision = collision.detect(tank_far, projectile_far)
    assert result_no_collision is False


def test_state_management():
    """Test game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.game_state
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test updating state with collision event
    state.update({"collision": True})
    updated_state = state.game_state
    assert updated_state["score"] == 10
    
    # Test resetting state
    state.reset()
    reset_state = state.game_state
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_protocol_compliance():
    """Test that all required modules are importable and functional."""
    # These imports should not raise ImportError
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Test that we can create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances are created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)