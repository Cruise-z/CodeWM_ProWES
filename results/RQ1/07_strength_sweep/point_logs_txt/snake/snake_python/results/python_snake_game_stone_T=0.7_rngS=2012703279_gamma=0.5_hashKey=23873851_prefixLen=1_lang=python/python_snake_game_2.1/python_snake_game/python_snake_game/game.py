"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game state, handles user input, updates
    the game objects, and determines game outcomes.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        # Store game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        
        # Game state variables
        self.score = 0
        self.game_over = False
        
    def handle_input(self, event: pygame.event.Event) -> None:
        """
        Handle user input events for changing snake direction.
        
        Args:
            event: Pygame event object
        """
        if event.type == pygame.KEYDOWN:
            # Prevent 180-degree turns
            if event.key == pygame.K_UP and self.snake.direction != (0, 1):
                self.snake.change_direction((0, -1))
            elif event.key == pygame.K_DOWN and self.snake.direction != (0, -1):
                self.snake.change_direction((0, 1))
            elif event.key == pygame.K_LEFT and self.snake.direction != (1, 0):
                self.snake.change_direction((-1, 0))
            elif event.key == pygame.K_RIGHT and self.snake.direction != (-1, 0):
                self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        snake_head = self.snake.get_head_position()
        
        # Check for food collision
        if Collision.check_food_collision(snake_head, 
                                         self.food.get_position(),
                                         self.segment_size):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if Collision.check_boundary_collision(snake_head,
                                             self.screen_width,
                                             self.screen_height,
                                             self.segment_size):
            self.game_over = True
            return
            
        # Check for self collision
        if Collision.check_self_collision(self.snake.get_segments(),
                                         self.segment_size):
            self.game_over = True
            return
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                else:
                    self.handle_input(event)
            
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_segments():
                pygame.draw.rect(screen, 
                               (0, 255, 0),  # Green color
                               pygame.Rect(segment[0], segment[1], 
                                         self.segment_size, self.segment_size))
            
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(screen,
                           (255, 0, 0),  # Red color
                           pygame.Rect(food_pos[0], food_pos[1], 
                                     self.segment_size, self.segment_size))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
        
        # Clean up
        pygame.quit()
        
        # Return success status
        return "success" if not self.game_over else "game_over"