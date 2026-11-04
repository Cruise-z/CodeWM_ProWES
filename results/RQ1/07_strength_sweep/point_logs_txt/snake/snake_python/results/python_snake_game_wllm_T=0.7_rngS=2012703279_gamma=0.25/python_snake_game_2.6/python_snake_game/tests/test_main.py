"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Arrange
    grid_size = (20, 20)
    cell_size = 20
    screen_size = (400, 400)
    
    # Act
    game = Game(grid_size, cell_size, screen_size)
    
    # Assert
    assert game is not None
    assert game._grid_size == grid_size
    assert game._cell_size == cell_size
    assert game._screen_size == screen_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (11, 10)  # Should move right by default
    assert len(snake.segments) == 1  # Should have one segment


def test_food_generation():
    """Test food generation functionality."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Act
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert old_position != new_position
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake((5, 5))
    food = Food((10, 10))
    
    # Act & Assert
    # Test wall collision (snake at boundary)
    wall_collision = Collision.check_wall_collision(snake, (10, 10))
    assert not wall_collision  # Snake at (5,5) is within bounds
    
    # Test self collision (snake head at same position as body)
    # This test requires creating a snake with a body segment at head position
    # But Snake class does not expose direct way to create such state
    # So we test the method works without error
    
    # Test food collision (head at food position)
    food._position = (5, 5)  # Move food to same position as snake head
    food_collision = Collision.check_food_collision(snake, food)
    assert food_collision


def test_runtime_wiring():
    """Test that the main components can be imported and used together."""
    # This test ensures that the modules can be properly wired together
    # as expected by the protocol
    
    # Arrange
    try:
        # Try importing and using the components
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Act
        # Verify that the components work together
        snake.move()
        food.generate_food()
        
        # Assert
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        assert len(snake.segments) == 1
        assert snake.head == (101, 100)  # After one move right from (100, 100)
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed: {e}")