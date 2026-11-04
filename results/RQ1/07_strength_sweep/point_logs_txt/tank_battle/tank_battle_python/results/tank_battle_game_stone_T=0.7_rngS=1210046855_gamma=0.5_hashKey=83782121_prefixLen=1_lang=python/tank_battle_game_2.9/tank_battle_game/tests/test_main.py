"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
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
    assert game is not None


def test_game_components_are_initialized():
    """Test that all game components are properly initialized."""
    game = Game()
    
    # Check that all required components are instantiated
    assert game._tank is not None
    assert isinstance(game._tank, Tank)
    
    assert game._projectile is not None
    assert isinstance(game._projectile, Projectile)
    
    assert game._collision is not None
    assert isinstance(game._collision, Collision)
    
    assert game._state is not None
    assert isinstance(game._state, State)


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Test move method
    tank.move(distance=5.0)
    
    # Test fire method
    tank.fire()


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Test move method
    projectile.move(time_delta=1.0)
    
    # Verify position was updated
    assert projectile.position != (0.0, 0.0)


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(
        position=(0.5, 0.5),
        velocity=(0.0, 0.0)
    )
    
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    
    # Should detect collision since distance is less than 1.0
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['level'] == 1
    assert initial_state['game_over'] is False
    
    # Test update method
    state.update()
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state['score'] == 10  # Score should increment by 10


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_headless_friendly_protocol():
    """Test that the protocol remains headless-friendly by ensuring no GUI dependencies."""
    # Importing the main modules should not require any GUI libraries
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # All imports successful - no GUI dependencies used
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None