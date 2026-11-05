"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game state, updates the game objects,
    and handles the game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each snake segment and grid cell in pixels
        """
        # Store game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=grid_width, grid_height=grid_height,
                        segment_size=segment_size, screen_width=screen_width,
                        screen_height=screen_height)
        
        # Game state variables
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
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
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self.update_game_state()
            
            # Draw everything
            self.draw(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "success" if not self.game_over else "game_over"
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        snake_head = self.snake.get_head_position()
        
        # Check for collisions
        # Boundary collision
        if Collision.check_boundary_collision(
            snake_head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.game_over = True
            return
        
        # Self collision
        if Collision.check_self_collision(
            self.snake.get_segments(), 
            self.segment_size
        ):
            self.game_over = True
            return
        
        # Food collision
        if Collision.check_food_collision(
            snake_head, 
            self.food.get_position(), 
            self.segment_size
        ):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()