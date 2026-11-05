"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rules
of the tank battle game work as expected according to the protocol.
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
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank(position=(1.0, 1.0))
    
    # This should not raise an exception
    tank.move()
    
    # Position should remain the same since move is stubbed
    assert tank.position == (1.0, 1.0)


def test_tank_firing():
    """Test that the Tank class can fire without errors."""
    tank = Tank()
    
    # This should not raise an exception
    tank.fire()


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Store original position
    original_position = projectile.position
    
    # Move the projectile
    projectile.move()
    
    # Check that position has updated correctly
    expected_position = (1.0, 1.0)
    assert projectile.position == expected_position


def test_projectile_interaction():
    """Test that the Projectile class can interact without errors."""
    projectile = Projectile()
    
    # This should not raise an exception
    projectile.interact()


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Create a tank and projectile that are close enough to collide
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0))
    
    # Should collide (distance is 1.0, which is less than 1.5)
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Create a tank and projectile that are far apart
    tank_far = Tank(position=(0.0, 0.0))
    projectile_far = Projectile(position=(3.0, 0.0))
    
    # Should not collide (distance is 3.0, which is greater than 1.5)
    result = collision.detect(tank_far, projectile_far)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Check that the state was updated
    updated_state = state.get_state()
    
    # Score should have increased
    assert updated_state['score'] == initial_state['score'] + 1
    
    # Health should remain the same
    assert updated_state['health'] == initial_state['health']
    
    # Game over should remain False
    assert updated_state['game_over'] == initial_state['game_over']


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()


def test_headless_friendly_protocol():
    """Test that the protocol is headless-friendly by ensuring no GUI dependencies."""
    # Since all modules are pure Python and don't depend on GUI libraries,
    # we can import and instantiate them directly
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # All classes should be instantiable without GUI dependencies
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)