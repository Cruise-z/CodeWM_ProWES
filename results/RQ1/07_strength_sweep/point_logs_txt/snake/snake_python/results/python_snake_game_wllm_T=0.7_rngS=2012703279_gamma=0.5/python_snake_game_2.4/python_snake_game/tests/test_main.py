"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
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
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Verify snake starts in the middle of the grid
    expected_start_pos = (game.grid_width // 2 * game.segment_size,
                         game.grid_height // 2 * game.segment_size)
    assert game.snake.head == expected_start_pos
    
    # Verify food position is generated
    assert game.food.position is not None
    
    # Cleanup
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a simple game for testing
    game = Game(screen_width=400, screen_height=300, grid_width=20, grid_height=15)
    
    # Store initial position
    initial_head = game.snake.head
    
    # Move snake right
    game.snake.change_direction((1, 0))
    game.snake.move()
    
    # Check that head moved correctly
    expected_new_head = (initial_head[0] + game.segment_size, initial_head[1])
    assert game.snake.head == expected_new_head
    
    # Move snake up
    game.snake.change_direction((0, -1))
    game.snake.move()
    
    # Check that head moved correctly
    expected_new_head = (expected_new_head[0], expected_new_head[1] - game.segment_size)
    assert game.snake.head == expected_new_head
    
    # Cleanup
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a simple game for testing
    game = Game(grid_width=10, grid_height=10)
    
    # Store initial food position
    initial_position = game.food.position
    
    # Generate new food
    game.food.generate_food()
    
    # Check that position changed
    assert game.food.position != initial_position
    
    # Check that position is within grid bounds
    pos_x, pos_y = game.food.position
    assert 0 <= pos_x < game.screen_width
    assert 0 <= pos_y < game.screen_height
    
    # Check that position aligns with grid
    assert pos_x % game.segment_size == 0
    assert pos_y % game.segment_size == 0
    
    # Cleanup
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a simple game for testing
    game = Game(grid_width=10, grid_height=10)
    
    # Test snake-food collision (should initially be False)
    food_collision = Collision.check_snake_food_collision(game.snake, game.food)
    assert food_collision is False
    
    # Move snake to food position manually
    game.snake._segments = [game.food.position]
    
    # Test snake-food collision (should now be True)
    food_collision = Collision.check_snake_food_collision(game.snake, game.food)
    assert food_collision is True
    
    # Test boundary collision (snake at edge)
    game.snake._segments = [(-10, 0)]  # Head off-screen to the left
    boundary_collision = Collision.check_snake_boundary_collision(game.snake, game.screen_width, game.screen_height)
    assert boundary_collision is True
    
    # Test self collision (snake collides with itself)
    game.snake._segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    self_collision = Collision.check_snake_self_collision(game.snake)
    assert self_collision is True
    
    # Cleanup
    pygame.quit()


def test_game_over_conditions():
    """Test game over conditions."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a simple game for testing
    game = Game(grid_width=10, grid_height=10)
    
    # Test boundary collision triggers game over
    game.snake._segments = [(-10, 0)]  # Head off-screen
    game.update()
    assert game.game_over is True
    
    # Reset game state
    game = Game(grid_width=10, grid_height=10)
    game.game_over = False
    
    # Test self collision triggers game over
    game.snake._segments = [(100, 100), (120, 100), (100, 100)]
    game.update()
    assert game.game_over is True
    
    # Cleanup
    pygame.quit()