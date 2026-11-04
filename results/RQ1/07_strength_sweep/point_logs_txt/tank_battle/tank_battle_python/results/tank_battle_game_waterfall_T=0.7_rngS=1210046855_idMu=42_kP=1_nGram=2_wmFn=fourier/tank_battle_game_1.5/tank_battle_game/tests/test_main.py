"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection rule functions as expected.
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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Verify initial position
    assert tank.x == 10.0
    assert tank.y == 20.0
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Verify new position
    assert tank.x == 15.0
    assert tank.y == 23.0


def test_tank_firing():
    """Test that the Tank class can fire projectiles correctly."""
    tank = Tank()
    
    # First fire should succeed
    projectile = tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert not tank.can_fire()  # Fire flag should be reset
    
    # Second fire should fail
    projectile2 = tank.fire()
    assert projectile2 is None
    
    # Reset firing capability
    tank.reset_firing()
    assert tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, speed=2.0)
    
    # Verify initial position and speed
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.speed == 2.0
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position
    assert projectile.x == 2.0  # 0 + 1 * 2
    assert projectile.y == 2.0  # 0 + 1 * 2


def test_collision_detection():
    """Test that the Collision class detects collisions correctly."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance = 5.0
    
    # Default threshold is 10.0, so this should not collide
    collision = Collision(threshold=10.0)
    assert not collision.detect(tank, projectile)
    
    # With smaller threshold, should collide
    collision_small = Collision(threshold=6.0)
    assert collision_small.detect(tank, projectile)
    
    # With even smaller threshold, should not collide
    collision_very_small = Collision(threshold=4.0)
    assert not collision_very_small.detect(tank, projectile)
    
    # Test with None projectile
    assert not collision.detect(tank, None)


def test_game_state_management():
    """Test that the State class manages game state correctly."""
    state = State(max_score=100, game_over_threshold=0)
    
    # Initialize state
    state.initialize()
    assert state.score == 0
    assert not state.is_game_over()
    
    # Test updating with healthy tank and active projectile
    tank = Tank(health=100)
    projectile = Projectile()
    
    state.update(tank, projectile)
    assert state.score == 0  # No hit yet
    
    # Make projectile inactive (simulating hit)
    projectile.active = False
    state.update(tank, projectile)
    assert state.score == 10  # Score should increase
    
    # Test game over condition
    tank.health = 0
    state.update(tank, None)
    assert state.is_game_over()
    
    # Test max score condition
    state.initialize()
    state.score = 990
    state.update(tank, None)
    assert state.is_game_over()


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # Import all modules to ensure they don't have circular dependencies
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create a complete game setup
    game = Game()
    
    # Verify all components are accessible
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Test that we can call methods on components
    game.tank.move(dx=1.0, dy=1.0)
    assert game.tank.x == 1.0
    assert game.tank.y == 1.0
    
    # Test firing
    projectile = game.tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Test projectile movement
    projectile.move(dx=1.0, dy=1.0)
    assert projectile.x == 1.0
    assert projectile.y == 1.0
    
    # Test collision detection
    tank = Tank(x=0.0, y=0.0)
    result = game.collision.detect(tank, projectile)
    assert isinstance(result, bool)
    
    # Test state updates
    game.state.initialize()
    assert game.state.score == 0
    assert not game.state.is_game_over()