"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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


def test_tank_creation():
    """Test that Tank objects can be created with default and custom parameters."""
    # Test default initialization
    tank = Tank()
    assert tank is not None
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_health() == 100
    
    # Test custom initialization
    custom_tank = Tank(initial_position=(10.0, 20.0), max_health=150)
    assert custom_tank.get_position() == (10.0, 20.0)
    assert custom_tank.get_health() == 150


def test_tank_movement():
    """Test that Tank objects can move correctly."""
    tank = Tank(initial_position=(0.0, 0.0))
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move((5.0, 3.0))
    new_pos = tank.get_position()
    
    assert new_pos == (5.0, 3.0)
    
    # Move again
    tank.move((-2.0, 1.0))
    final_pos = tank.get_position()
    
    assert final_pos == (3.0, 4.0)


def test_tank_firing():
    """Test that Tank objects can fire projectiles correctly."""
    tank = Tank(initial_position=(10.0, 10.0))
    
    # Fire a projectile
    projectile_pos = tank.fire()
    assert projectile_pos == (10.0, 10.0)
    
    # Destroy the tank and try to fire again
    tank.take_damage(100)
    assert tank.is_destroyed() == True
    
    # Should not be able to fire when destroyed
    destroyed_projectile_pos = tank.fire()
    assert destroyed_projectile_pos is None


def test_projectile_movement():
    """Test that Projectile objects can move correctly."""
    projectile = Projectile(
        initial_position=(0.0, 0.0),
        initial_velocity=(2.0, 3.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Move the projectile
    projectile.move()
    pos_after_move = projectile.get_position()
    
    assert pos_after_move == (2.0, 3.0)
    
    # Move again
    projectile.move()
    pos_after_second_move = projectile.get_position()
    
    assert pos_after_second_move == (4.0, 6.0)


def test_projectile_interaction():
    """Test that Projectile objects can interact with Tanks correctly."""
    # Create a tank at position (0, 0)
    tank = Tank(initial_position=(0.0, 0.0))
    
    # Create a projectile that hits the tank
    projectile = Projectile(
        initial_position=(5.0, 0.0),  # Close enough to hit
        initial_velocity=(0.0, 0.0)
    )
    projectile.set_active(True)
    
    # Interact - should damage the tank
    result = projectile.interact(tank)
    
    assert result is True
    assert tank.get_health() == 75  # 100 - 25
    
    # Projectile should be deactivated after impact
    assert projectile.get_active() is False
    
    # Try to interact again - should fail because projectile is inactive
    result2 = projectile.interact(tank)
    assert result2 is False
    
    # Create another projectile that doesn't hit
    projectile2 = Projectile(
        initial_position=(20.0, 0.0),  # Far away
        initial_velocity=(0.0, 0.0)
    )
    projectile2.set_active(True)
    
    # Interact - should not damage the tank
    result3 = projectile2.interact(tank)
    
    assert result3 is False
    assert tank.get_health() == 75  # No change


def test_collision_detection():
    """Test that Collision objects can detect collisions properly."""
    # Create a tank at position (0, 0)
    tank = Tank(initial_position=(0.0, 0.0))
    
    # Create a projectile that hits the tank
    projectile = Projectile(
        initial_position=(5.0, 0.0),  # Close enough to hit
        initial_velocity=(0.0, 0.0)
    )
    projectile.set_active(True)
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision - should be true
    collision_result = collision.detect_tank_projectile_collision(tank, projectile)
    
    assert collision_result is True
    
    # Deactivate projectile and try again
    projectile.set_active(False)
    collision_result2 = collision.detect_tank_projectile_collision(tank, projectile)
    
    assert collision_result2 is False
    
    # Destroy the tank and try again
    tank.take_damage(100)
    collision_result3 = collision.detect_tank_projectile_collision(tank, projectile)
    
    assert collision_result3 is False


def test_state_management():
    """Test that State objects can manage game state correctly."""
    # Create game components
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(5.0, 0.0),  # Close enough to hit
        initial_velocity=(0.0, 0.0)
    )
    projectile.set_active(True)
    collision = Collision()
    state = State()
    
    # Update state - should detect collision and end game
    state.update(tank, projectile, collision)
    
    # Game should be over and projectiles should win
    assert state.is_game_over() is True
    assert state.get_winner() == "Projectiles"
    
    # Reset the game state
    state.reset()
    
    # After reset, game should not be over
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Test with a non-colliding projectile
    projectile2 = Projectile(
        initial_position=(20.0, 0.0),  # Far away
        initial_velocity=(0.0, 0.0)
    )
    projectile2.set_active(True)
    
    # Update state - no collision, game should continue
    state.update(tank, projectile2, collision)
    
    # Game should still not be over
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that the main components work together correctly."""
    # This test ensures the core modules can be imported and used together
    game = Game()
    
    # Verify that all expected components are accessible
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (even though the implementation is stubbed)
    # This test ensures the modules can be wired together without runtime errors
    try:
        # Call run method (it's a stub in the current implementation)
        game.run()
        # If we reach here without exception, wiring is good
        assert True
    except Exception as e:
        # If there's an exception, fail the test
        pytest.fail(f"Runtime wiring failed: {str(e)}")