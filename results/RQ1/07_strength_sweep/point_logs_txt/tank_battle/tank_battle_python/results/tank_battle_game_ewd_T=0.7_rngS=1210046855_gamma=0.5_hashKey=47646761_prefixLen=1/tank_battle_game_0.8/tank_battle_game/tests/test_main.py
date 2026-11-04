"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are instances of correct classes
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game loop executed successfully"


def test_tank_movement():
    """Test that Tank class can be instantiated and has move method."""
    tank = Tank()
    
    # Should have move method
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Should not raise exception when calling move
    tank.move()


def test_tank_firing():
    """Test that Tank class has fire method."""
    tank = Tank()
    
    # Should have fire method
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))
    
    # Should not raise exception when calling fire
    tank.fire()


def test_projectile_movement():
    """Test that Projectile class can be instantiated and has move method."""
    projectile = Projectile()
    
    # Should have move method
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Should not raise exception when calling move
    projectile.move()


def test_projectile_interaction():
    """Test that Projectile class has interact method."""
    projectile = Projectile()
    
    # Should have interact method
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))
    
    # Should not raise exception when calling interact
    projectile.interact()


def test_collision_detection():
    """Test that Collision class can be instantiated and has detect method."""
    collision = Collision()
    
    # Should have detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_management():
    """Test that State class can be instantiated and has update method."""
    state = State()
    
    # Should have update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Should not raise exception when calling update
    state.update()
    
    # Should have get_state method
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'get_state'))
    
    # Should have set_state method
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'set_state'))


def test_state_get_and_set():
    """Test State class get_state and set_state methods."""
    initial_state = {'score': 100, 'level': 1}
    state = State(initial_state)
    
    # Test get_state returns a copy
    retrieved_state = state.get_state()
    assert retrieved_state == initial_state
    retrieved_state['score'] = 200
    assert state.get_state()['score'] == 100  # Original unchanged
    
    # Test set_state works correctly
    new_state = {'score': 300, 'level': 2, 'lives': 3}
    state.set_state(new_state)
    assert state.get_state() == new_state
    
    # Test set_state with invalid input raises TypeError
    with pytest.raises(TypeError):
        state.set_state("invalid")


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # Import all modules to verify they can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all components are accessible through game
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state
    
    # Verify all methods can be called
    game.run()
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()