"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Initialize pygame before creating game instance
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components were initialized correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify snake and food were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Cleanup
    pygame.quit()


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This tests one small core rule: snake movement in a given direction.
    """
    # Initialize pygame
    pygame.init()
    
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position, segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved in the current direction (right by default)
    new_head = snake.get_head_position()
    
    # Head should have moved 20 pixels to the right (default direction is (1, 0))
    expected_x = initial_head[0] + 20
    expected_y = initial_head[1]
    
    assert new_head[0] == expected_x
    assert new_head[1] == expected_y
    
    # Cleanup
    pygame.quit()


def test_food_generation():
    """
    Test food generation functionality.
    
    This verifies that food can be generated at random positions.
    """
    # Initialize pygame
    pygame.init()
    
    # Create food in a 40x30 grid with 20px segments
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Verify initial food position is set
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify position is within grid bounds
    x, y = position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size
    
    # Generate new food and verify it's different
    old_position = position
    food.generate_food()
    new_position = food.get_position()
    
    # Position might be the same, but it's a valid position within bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size
    
    # Cleanup
    pygame.quit()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This tests one small core rule: collision between snake and food.
    """
    # Initialize pygame
    pygame.init()
    
    # Create snake and food
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(40, 30, 20)
    
    # Place food at the same position as snake head
    food.position = (100, 100)
    
    # Check for collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    
    # Should be True since they're at the same position
    assert collision_result is True
    
    # Place food at a different position
    food.position = (150, 150)
    
    # Check for collision again
    collision_result = Collision.check_snake_food_collision(snake, food)
    
    # Should be False since they're at different positions
    assert collision_result is False
    
    # Cleanup
    pygame.quit()


def test_game_loop_integration():
    """
    Test integration of core game components in a minimal way.
    
    This verifies that the main components can work together without errors.
    """
    # Initialize pygame
    pygame.init()
    
    # Create game instance
    game = Game(screen_width=400, screen_height=300, 
                grid_width=20, grid_height=15, segment_size=20)
    
    # Verify game components are properly linked
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Verify snake starts at correct position (middle of grid)
    head_pos = game.snake.get_head_position()
    expected_x = game.grid_width // 2 * game.segment_size
    expected_y = game.grid_height // 2 * game.segment_size
    
    assert head_pos[0] == expected_x
    assert head_pos[1] == expected_y
    
    # Verify food is placed somewhere
    food_pos = game.food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Cleanup
    pygame.quit()