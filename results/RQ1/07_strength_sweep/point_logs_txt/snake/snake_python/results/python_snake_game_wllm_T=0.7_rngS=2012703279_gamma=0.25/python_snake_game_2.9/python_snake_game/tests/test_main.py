"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game components are initialized
    assert game.grid_size == (20, 20)
    assert game.cell_size == 20
    assert game.screen_size == (400, 400)
    
    # Verify snake, food, and collision components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert not game._game_over
    assert game._score == 0
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert snake.direction == (1, 0)  # Moving right
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify position after move
    assert snake.head == (11, 10)  # Moved right by 1
    assert len(snake.segments) == 1  # No growth yet
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Move down
    snake.move()
    
    # Verify new position
    assert snake.head == (11, 11)  # Moved down by 1
    assert len(snake.segments) == 1  # No growth yet
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food with specific grid size
    food = Food((10, 10))
    
    # Verify initial position is within grid bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (though not guaranteed, very likely)
    # Just verify they're still within bounds
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create test snake and food
    snake = Snake((5, 5))
    food = Food((10, 10))
    
    # Test wall collision (snake at boundary)
    wall_snake = Snake((0, 5))  # At left edge
    collision = Collision()
    
    # Should not collide with wall initially
    assert not collision.check_wall_collision(snake, (10, 10))
    
    # Should collide with wall when at boundary
    assert collision.check_wall_collision(wall_snake, (10, 10))
    
    # Test self collision (snake with itself)
    # Create a snake that will collide with itself
    self_collision_snake = Snake((5, 5))
    self_collision_snake.change_direction((1, 0))  # Move right
    self_collision_snake.move()  # Now head is at (6, 5)
    self_collision_snake.change_direction((0, 1))  # Move down
    self_collision_snake.move()  # Now head is at (6, 6)
    self_collision_snake.change_direction((-1, 0))  # Move left
    self_collision_snake.move()  # Now head is at (5, 6)
    self_collision_snake.change_direction((0, -1))  # Move up
    self_collision_snake.move()  # Now head is at (5, 5) - back to start
    
    # This creates a self collision case
    assert collision.check_self_collision(self_collision_snake)
    
    # Test food collision
    food_snake = Snake((5, 5))
    food.position = (5, 5)  # Food at same position as snake head
    assert collision.check_food_collision(food_snake, food)
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core components in the game."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test that snake moves correctly
    initial_head = game._snake.head
    game._snake.move()
    moved_head = game._snake.head
    
    # Head should have moved
    assert moved_head != initial_head
    
    # Test that snake grows when eating food
    original_length = len(game._snake.segments)
    game._snake.grow()
    game._snake.move()
    new_length = len(game._snake.segments)
    
    # Length should increase after growing
    assert new_length > original_length
    
    # Test collision detection
    collision = Collision()
    wall_snake = Snake((0, 5))
    assert collision.check_wall_collision(wall_snake, (10, 10))
    
    # Clean up
    pygame.quit()