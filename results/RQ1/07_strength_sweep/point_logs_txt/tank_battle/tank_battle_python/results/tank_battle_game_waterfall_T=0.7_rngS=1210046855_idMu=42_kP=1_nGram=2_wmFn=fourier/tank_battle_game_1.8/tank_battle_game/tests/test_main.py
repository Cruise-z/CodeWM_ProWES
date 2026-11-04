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
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank cannot fire again immediately
    assert isinstance(projectile, Projectile)
    assert not tank.can_fire()
    
    # Reset firing capability
    tank.reset_firing()
    assert tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, speed=2.0)
    
    # Verify initial position
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position
    assert projectile.x == 2.0  # speed * dx = 2.0 * 1.0
    assert projectile.y == 2.0  # speed * dy = 2.0 * 1.0


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    collision = Collision()
    
    # Create a tank and projectile close enough to collide
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0)  # Distance = sqrt(50) ≈ 7.07 < 10.0
    
    # Verify collision is detected
    assert collision.detect(tank, projectile)
    
    # Create a tank and projectile far apart
    tank_far = Tank(x=0.0, y=0.0)
    projectile_far = Projectile(x=15.0, y=15.0)  # Distance = sqrt(450) ≈ 21.21 > 10.0
    
    # Verify no collision is detected
    assert not collision.detect(tank_far, projectile_far)


def test_game_state_management():
    """Test that the State class manages game state correctly."""
    state = State(max_score=100, health_threshold=0)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert not state.game_over
    assert state.winner is None
    
    # Create a tank and projectile
    tank = Tank(health=50)
    projectile = Projectile()
    
    # Update state with a destroyed projectile
    state.update(tank, projectile)
    
    # Verify score increased
    assert state.score == 10
    
    # Check that game is not over yet
    assert not state.game_over
    assert state.winner is None


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # This test ensures that the imports work correctly and the basic wiring
    # between modules functions as expected
    
    # Import all necessary classes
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
    
    # Verify all instances were created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic functionality works together
    assert tank.can_fire()
    fired_projectile = tank.fire()
    assert fired_projectile is not None
    assert not tank.can_fire()
    
    # Verify collision detection works with actual objects
    assert collision.detect(tank, fired_projectile) is False  # Default distance is too far