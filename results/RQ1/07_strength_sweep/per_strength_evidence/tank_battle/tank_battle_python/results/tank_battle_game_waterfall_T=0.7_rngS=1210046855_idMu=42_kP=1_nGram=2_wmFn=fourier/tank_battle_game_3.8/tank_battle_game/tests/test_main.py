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


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created and tank state updated
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.is_firing is True
    assert tank.can_fire_flag is False


def test_projectile_movement():
    """Test that the Projectile class moves properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile.x
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x > initial_x


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(5.0, 0.0)  # Close enough to collide
    collision = Collision()
    
    # Check collision detection
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_updates():
    """Test that the State class updates correctly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial values
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Check game over status
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that the main runtime components can be wired together."""
    # This test ensures that all the imported modules work together as expected
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game_components = {
        'tank': Tank(),
        'projectile': Projectile(0.0, 0.0),
        'collision': Collision(),
        'state': State()
    }
    
    # Verify all components were created successfully
    for name, component in game_components.items():
        assert component is not None, f"Failed to create {name}"
    
    # Verify Game can be instantiated with these components
    game = Game()
    assert isinstance(game, Game)
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)