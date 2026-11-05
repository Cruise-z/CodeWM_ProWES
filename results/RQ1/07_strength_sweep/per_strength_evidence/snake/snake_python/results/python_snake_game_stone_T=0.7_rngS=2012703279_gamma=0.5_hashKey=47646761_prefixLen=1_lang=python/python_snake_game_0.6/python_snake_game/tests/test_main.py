"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert - Move right
    original_head = snake.get_head_position()
    snake.change_direction((1, 0))  # Right
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size, original_head[1])
    
    # Act & Assert - Move down
    snake.change_direction((0, 1))  # Down
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size, original_head[1] + segment_size)
    
    # Act & Assert - Move left
    snake.change_direction((-1, 0))  # Left
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size - segment_size, original_head[1] + segment_size)
    
    # Act & Assert - Move up
    snake.change_direction((0, -1))  # Up
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0], original_head[1] + segment_size)


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should be within grid bounds
    assert 0 <= new_position[0] // segment_size < grid_width
    assert 0 <= new_position[1] // segment_size < grid_height
    # Position should be in pixel coordinates
    assert new_position[0] % segment_size == 0
    assert new_position[1] % segment_size == 0


def test_collision_detection():
    """Test that Collision detection works correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert - Wall collision (left boundary)
    wall_collision = collision.check_wall_collision((-1, 100))
    assert wall_collision is True
    
    # Act & Assert - Wall collision (right boundary)
    wall_collision = collision.check_wall_collision((screen_width, 100))
    assert wall_collision is True
    
    # Act & Assert - Wall collision (top boundary)
    wall_collision = collision.check_wall_collision((100, -1))
    assert wall_collision is True
    
    # Act & Assert - Wall collision (bottom boundary)
    wall_collision = collision.check_wall_collision((100, screen_height))
    assert wall_collision is True
    
    # Act & Assert - No wall collision
    no_collision = collision.check_wall_collision((100, 100))
    assert no_collision is False
    
    # Act & Assert - Food collision
    food_collision = collision.check_food_collision((100, 100), (100, 100))
    assert food_collision is True
    
    # Act & Assert - No food collision
    no_food_collision = collision.check_food_collision((100, 100), (200, 200))
    assert no_food_collision is False
    
    # Act & Assert - Self collision
    self_collision = collision.check_self_collision((100, 100), [(100, 100)])
    assert self_collision is True
    
    # Act & Assert - No self collision
    no_self_collision = collision.check_self_collision((100, 100), [(200, 200)])
    assert no_self_collision is False


def test_game_integration():
    """Test integration between game components."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act - Initialize game objects
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Assert - Verify correct instantiation
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Act - Test snake initial position
    initial_head = snake.get_head_position()
    expected_initial = (400, 300)  # Center of 800x600 screen
    assert initial_head == expected_initial
    
    # Act - Test food position is valid
    food_position = food.get_position()
    assert 0 <= food_position[0] < 800
    assert 0 <= food_position[1] < 600
    
    # Act - Test snake grows when eating food (simulate)
    original_length = len(snake.get_all_positions())
    snake.grow()
    new_length = len(snake.get_all_positions())
    assert new_length == original_length + 1