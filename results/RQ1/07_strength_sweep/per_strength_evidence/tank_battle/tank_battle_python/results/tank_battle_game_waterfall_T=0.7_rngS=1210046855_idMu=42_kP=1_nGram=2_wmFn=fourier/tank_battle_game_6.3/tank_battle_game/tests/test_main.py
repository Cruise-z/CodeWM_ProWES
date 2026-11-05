"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main components can be instantiated and wired together properly.
    
    This test verifies the basic runtime setup and dependency injection work correctly.
    """
    # Test that we can create a Game instance
    game = Game()
    
    # Verify all required components are present and initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test ensures that the collision detection logic works as expected
    with a simple scenario.
    """
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at the same position
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test that collision is detected when objects are at the same position
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Move the projectile away and test that collision is no longer detected
    projectile.x = 2.0
    projectile.y = 2.0
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Test with a projectile close enough to trigger collision
    projectile.x = 0.5
    projectile.y = 0.5
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_updates():
    """
    Test that game state can be updated properly.
    
    This test ensures that score tracking and game over conditions work correctly.
    """
    # Create game state
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Update score again
    state.update_score()
    assert state.score == 2
    
    # Test that game is not over initially
    assert state.is_game_over() is False


def test_tank_movement():
    """
    Test that tank movement logic works as expected.
    
    This test ensures that the tank moves correctly in its current direction.
    """
    # Create tank
    tank = Tank()
    
    # Set initial position
    tank.x = 0.0
    tank.y = 0.0
    
    # Set direction
    tank.direction = 1.0
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move tank
    tank.move()
    
    # Check that tank moved in the correct direction
    # With direction=1.0, tank should move forward by 1.0 in both x and y
    assert tank.x == initial_x + 1.0 * tank.direction
    assert tank.y == initial_y + 1.0 * tank.direction


def test_tank_firing():
    """
    Test that tank firing logic works as expected.
    
    This test ensures that tanks can fire projectiles and that firing is properly
    constrained to prevent consecutive firing without recharging.
    """
    # Create tank
    tank = Tank()
    
    # Ensure tank can fire initially
    assert tank.can_fire() is True
    
    # Fire projectile
    projectile = tank.fire()
    
    # Check that projectile was created and firing flag was reset
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.can_fire() is False
    
    # Try to fire again - should not create another projectile
    projectile2 = tank.fire()
    assert projectile2 is None
    
    # Reset firing capability (simulating recharge)
    tank.can_fire_flag = True
    
    # Now should be able to fire again
    projectile3 = tank.fire()
    assert projectile3 is not None
    assert tank.can_fire() is False


def test_projectile_movement():
    """
    Test that projectile movement logic works as expected.
    
    This test ensures that projectiles move correctly based on their direction and speed.
    """
    # Create projectile
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move projectile
    projectile.move()
    
    # Check that projectile moved in the correct direction
    # With speed=2.0 and direction=1.0, it should move forward by 2.0 in both x and y
    expected_x = initial_x + projectile.speed * projectile.direction
    expected_y = initial_y + projectile.speed * projectile.direction
    
    assert projectile.x == expected_x
    assert projectile.y == expected_y


def test_projectile_off_screen():
    """
    Test that projectile off-screen detection works correctly.
    
    This test ensures that we can properly detect when projectiles leave the play area.
    """
    # Create projectile within screen bounds
    projectile = Projectile(50.0, 50.0, 1.0)
    
    # Check that projectile is not off-screen initially
    assert projectile.is_off_screen(100, 100) is False
    
    # Move projectile outside horizontal bounds
    projectile.x = -1.0
    assert projectile.is_off_screen(100, 100) is True
    
    # Reset and move outside vertical bounds
    projectile.x = 50.0
    projectile.y = -1.0
    assert projectile.is_off_screen(100, 100) is True
    
    # Reset and move outside both bounds
    projectile.x = 101.0
    projectile.y = 101.0
    assert projectile.is_off_screen(100, 100) is True