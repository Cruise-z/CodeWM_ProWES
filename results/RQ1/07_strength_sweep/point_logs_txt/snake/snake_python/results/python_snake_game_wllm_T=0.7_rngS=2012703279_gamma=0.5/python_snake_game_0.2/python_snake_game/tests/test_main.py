"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    # Arrange & Act
    snake = Snake((100, 100))
    
    # Assert
    assert snake is not None
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    # Arrange & Act
    food = Food(20, 15)
    
    # Assert
    assert food is not None
    assert food._segment_size == 20
    assert food._grid_width == 20
    assert food._grid_height == 15
    assert food._is_eaten is True


def test_collision_detection():
    """Test that the Collision class works correctly with basic rectangles."""
    # Arrange
    rect1 = pygame.Rect(0, 0, 10, 10)
    rect2 = pygame.Rect(5, 5, 10, 10)
    rect3 = pygame.Rect(15, 15, 10, 10)
    
    # Act & Assert
    assert Collision.check_collision(rect1, rect2) is True
    assert Collision.check_collision(rect1, rect3) is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Assert
    assert snake.head == (100, 80)  # Should have moved up by segment size


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    initial_length = len(snake.segments)
    snake.grow()
    
    # Assert
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    snake = Snake((100, 100))
    food = Food(20, 15)
    
    # Act
    food.generate_food(snake.segments)
    
    # Assert
    assert food.is_eaten() is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_basic_runtime_wiring():
    """Test that all core modules can be imported and used together."""
    # Arrange & Act & Assert
    try:
        # These imports should work without errors
        from python_snake_game import Game, Snake, Food, Collision
        
        # Create instances
        game = Game(800, 600, 20, 10)
        snake = Snake((400, 300))
        food = Food(40, 30, 20)
        collision = Collision()
        
        # Verify they are properly instantiated
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except Exception as e:
        pytest.fail(f"Basic runtime wiring failed: {e}")