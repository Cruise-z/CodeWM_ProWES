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
    """Test that the game can be initialized without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == 10
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Moving right initially
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moved right by 20 pixels
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert snake.length == 2
    
    # Change direction
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 80)  # Moved up by 20 pixels
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation and eating logic."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial position
    initial_pos = food.get_position()
    assert isinstance(initial_pos, tuple)
    assert len(initial_pos) == 2
    
    # Create a snake to test eating
    snake = Snake(initial_position=(initial_pos[0], initial_pos[1]), segment_size=20)
    
    # Verify food is eaten
    assert food.is_eaten(snake.head) is True
    
    # Generate new food
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Verify new position is different
    assert old_pos != new_pos
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create collision detector
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Create a snake
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test no collision case
    segments = snake.get_segments()
    assert collision.check_collision(snake.head, segments) is False
    
    # Test wall collision - head too far left
    snake_left = Snake(initial_position=(-10, 100), segment_size=20)
    segments_left = snake_left.get_segments()
    assert collision.check_collision(snake_left.head, segments_left) is True
    
    # Test wall collision - head too far up
    snake_up = Snake(initial_position=(100, -10), segment_size=20)
    segments_up = snake_up.get_segments()
    assert collision.check_collision(snake_up.head, segments_up) is True
    
    # Test self collision - create a simple self collision scenario
    # Create a snake with two segments that will collide when moved
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.grow()  # Now has 2 segments
    # Manually set a position that would cause self collision
    snake_self._segments = [(100, 100), (100, 100)]  # Two segments at same position
    segments_self = snake_self.get_segments()
    assert collision.check_self_collision(snake_self.head, segments_self) is True
    
    # Clean up
    pygame.quit()


def test_game_loop_integration():
    """Test integration of core game components."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, 
                grid_width=40, grid_height=30, segment_size=20, initial_speed=5)
    
    # Verify game components are correctly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Test basic update cycle
    original_score = game.score
    original_game_over = game.game_over
    
    # Simulate one update cycle
    game.update()
    
    # Score should remain unchanged since no food was eaten
    assert game.score == original_score
    # Game should not be over initially
    assert game.game_over == original_game_over
    
    # Test that we can run the game loop for a short time
    # Note: We don't actually run the full loop here due to complexity
    # But we verify that the method exists and can be called
    assert hasattr(game, 'run_game')
    
    # Clean up
    pygame.quit()