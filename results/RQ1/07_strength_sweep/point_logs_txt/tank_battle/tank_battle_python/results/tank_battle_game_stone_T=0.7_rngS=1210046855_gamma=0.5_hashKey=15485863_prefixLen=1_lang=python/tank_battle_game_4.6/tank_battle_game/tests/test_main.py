"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move in different directions."""
    tank = Tank(x=10.0, y=10.0)
    
    # Test forward movement
    tank.move("forward")
    assert tank.y == 15.0  # 10.0 + 5.0 speed
    
    # Test backward movement
    tank.move("backward")
    assert tank.y == 10.0  # 15.0 - 5.0 speed
    
    # Test left movement
    tank.move("left")
    assert tank.x == 5.0  # 10.0 - 5.0 speed
    
    # Test right movement
    tank.move("right")
    assert tank.x == 10.0  # 5.0 + 5.0 speed


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Initially tank should be able to fire
    assert tank.can_fire()
    
    # Fire a projectile
    projectile = tank.fire()
    
    assert isinstance(projectile, Projectile)
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert not tank.can_fire()  # Should be on cooldown
    
    # After cooldown, tank should be able to fire again
    tank.update()  # Reduce cooldown
    assert tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class moves correctly."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Move the projectile
    projectile.move()
    
    assert projectile.y == 10.0  # 0.0 + 10.0 speed


def test_projectile_interaction():
    """Test that the Projectile class interacts with the environment."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Projectile should be active initially
    assert projectile.is_active()
    
    # Move projectile beyond boundary
    for _ in range(101):  # Move beyond 1000.0 boundary
        projectile.move()
    
    # Projectile should be inactive after going out of bounds
    assert not projectile.is_active()


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=15.0, y=15.0)  # Within collision distance
    
    collision = Collision()
    
    # Should detect collision since distance is 21.21 < 20.0 (collision distance)
    assert collision.detect(tank, projectile)
    
    # Move projectile further away
    projectile.x = 30.0
    projectile.y = 30.0
    
    # Should not detect collision since distance is 42.43 > 20.0 (collision distance)
    assert not collision.detect(tank, projectile)


def test_state_management():
    """Test that the State class can update game state."""
    state = State()
    
    # Initial state
    assert state.score == 0
    assert state.health == 100
    assert not state.game_over
    
    # Create a tank and inactive projectile
    tank = Tank()
    projectile = Projectile(x=0.0, y=0.0)
    projectile.active = False  # Make it inactive
    
    # Update state
    state.update(tank, projectile)
    
    # Score should increase
    assert state.score == 10
    
    # Health should remain the same (no damage in this test)
    assert state.health == 100
    
    # Game should not be over
    assert not state.game_over


def test_game_run_integration():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    # Note: This test doesn't actually verify game logic,
    # just that the components can be called together
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        assert False, "Game.run() should not raise exceptions"