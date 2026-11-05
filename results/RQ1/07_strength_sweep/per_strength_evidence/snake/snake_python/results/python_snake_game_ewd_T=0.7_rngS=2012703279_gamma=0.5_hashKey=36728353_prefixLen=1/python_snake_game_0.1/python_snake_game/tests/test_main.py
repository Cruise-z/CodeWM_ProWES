"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert
    assert snake is not None
    assert snake.segment_size == segment_size
    assert snake.segments[0] == initial_position
    assert snake.direction == (segment_size, 0)  # Moving right by default


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert food is not None
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert collision is not None
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert new_head == (120, 100)  # Should have moved right by 20 pixels
    assert len(snake.get_all_segments()) == 1  # Length should remain 1


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_length = len(snake.get_all_segments())
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.get_all_segments()[-1] == (100, 100)  # New segment at tail


def test_food_generation():
    """Test that food can be generated at a valid position."""
    # Arrange
    food = Food(20, 15, 20)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert new_position != initial_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert all(isinstance(coord, int) for coord in new_position)


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision(20, 15, 20)
    
    # Act & Assert
    # Test valid positions (should not collide)
    assert not collision.check_boundary_collision((100, 100))
    assert not collision.check_boundary_collision((0, 0))
    assert not collision.check_boundary_collision((380, 280))
    
    # Test invalid positions (should collide)
    assert collision.check_boundary_collision((-10, 100))
    assert collision.check_boundary_collision((100, -10))
    assert collision.check_boundary_collision((400, 100))
    assert collision.check_boundary_collision((100, 300))


def test_self_collision_detection():
    """Test self collision detection."""
    # Arrange
    collision = Collision(20, 15, 20)
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with body
    
    # Act & Assert
    assert collision.check_self_collision(snake_segments) is True
    
    # Test case where head doesn't collide with body
    snake_segments_no_collision = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_segments_no_collision) is False


def test_food_collision_detection():
    """Test food collision detection."""
    # Arrange
    collision = Collision(20, 15, 20)
    
    # Act & Assert
    # Test collision
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    
    # Test no collision
    assert collision.check_food_collision((100, 100), (120, 100)) is False


def test_game_loop_integration():
    """Test integration of core components in a simplified game loop."""
    # Arrange
    game = Game(800, 600, 20, 15, 20)
    
    # Act
    # Test that we can access all required components
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Assert
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Test that the game can be instantiated without errors
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test verifies that all modules can be imported and work together
    # as expected in the runtime environment
    
    # Arrange & Act
    try:
        # These imports should not raise ImportError
        from python_snake_game import Game, Snake, Food, Collision
        
        # Create instances to verify they work
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Assert
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
    except ImportError as e:
        pytest.fail(f"Failed to import game components: {e}")
    except Exception as e:
        pytest.fail(f"Error creating game components: {e}")