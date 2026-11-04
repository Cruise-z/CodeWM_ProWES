"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all components are properly initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that Tank can move."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Call move method - should not raise an exception
    tank.move(distance=1.0)


def test_projectile_movement():
    """Test that Projectile can move."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Call move method - should not raise an exception
    projectile.move(time_delta=1.0)


def test_collision_detection():
    """Test that Collision can detect collisions."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    
    collision = Collision()
    
    # Call detect method - should not raise an exception
    result = collision.detect(tank, [projectile])
    
    # Since the distance is less than 1.0, we expect a collision
    assert result is True


def test_state_update():
    """Test that State can update game state."""
    state = State()
    
    # Call update method - should not raise an exception
    state.update()


def test_game_run():
    """Test that Game can run without exceptions."""
    game = Game()
    
    # Call run method - should not raise an exception
    # Note: This test doesn't verify the exact behavior since it's a simple mock
    # implementation, but at least it shouldn't crash
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_component_interactions():
    """Test basic interactions between components."""
    # Create all components
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(1.0, 1.0), velocity=(0.0, 0.0))
    collision = Collision()
    state = State()
    
    # Test that we can call methods on each component
    tank.move()
    tank.fire()
    
    projectile.move()
    projectile.interact()
    
    # Check collision detection works
    collision_result = collision.detect(tank, [projectile])
    
    # Update game state
    state.update()
    
    # Basic assertions to ensure components work together
    assert isinstance(collision_result, bool)
    assert 'score' in state.game_data
    assert 'health' in state.game_data
    assert 'level' in state.game_data
    assert 'game_over' in state.game_data