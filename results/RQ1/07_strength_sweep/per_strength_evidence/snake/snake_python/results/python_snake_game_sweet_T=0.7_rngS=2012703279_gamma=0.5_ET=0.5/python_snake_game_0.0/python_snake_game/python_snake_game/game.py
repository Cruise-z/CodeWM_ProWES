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
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game elements, and
    controls the main game loop.
    """
    
    def __init__(self, window_width: int = 800, window_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window settings
        self.window_width = window_width
        self.window_height = window_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game elements
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size,
                             grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Pygame setup
        self.screen = None
        self.clock = None
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.window_width, self.window_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        self.running = True
        while self.running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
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
            
            # Draw everything
            self.draw(font)
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()
        
        # Return game result
        if self.game_over:
            return "lose"
        else:
            return "win"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        
        # Check boundary collision
        if self.collision.check_boundary_collision(head_position):
            self.game_over = True
            return
            
        # Check self collision
        if self.snake.check_collision_with_self():
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_collision(head_position, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def draw(self, font: pygame.font.Font) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            font: Pygame font object for rendering text
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()