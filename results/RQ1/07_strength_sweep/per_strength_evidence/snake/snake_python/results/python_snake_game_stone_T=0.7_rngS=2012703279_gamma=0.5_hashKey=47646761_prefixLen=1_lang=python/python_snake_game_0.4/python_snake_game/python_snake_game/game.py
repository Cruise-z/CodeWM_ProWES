"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game elements, and handles
    the main game loop execution.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each game segment in pixels
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Game objects
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "game_over" if self.game_over else "quit"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Get current game state
        snake_segments = self.snake.get_segments()
        snake_head = self.snake.head
        food_position = self.food.get_position()
        
        # Check for collisions
        collisions = self.collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle game over conditions
        if collisions["head_wall_collision"] or collisions["head_self_collision"]:
            self.game_over = True
            return
        
        # Check if food was eaten
        if collisions["food_collision"]:
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food(snake_segments)
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()