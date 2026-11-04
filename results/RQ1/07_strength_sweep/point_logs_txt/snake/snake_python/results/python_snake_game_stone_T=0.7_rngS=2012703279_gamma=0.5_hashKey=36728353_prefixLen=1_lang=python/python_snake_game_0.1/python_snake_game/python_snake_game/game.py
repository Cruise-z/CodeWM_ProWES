"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, manages game state,
and coordinates between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input,
    updates game objects, and determines game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: Size of each grid cell in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Grid configuration
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
    def handle_input(self, event: pygame.event.Event) -> None:
        """
        Handle user input events.
        
        Args:
            event: Pygame event object
        """
        if event.type == pygame.KEYDOWN:
            if event.key == pygame.K_UP:
                self.snake.change_direction((0, -self.segment_size))
            elif event.key == pygame.K_DOWN:
                self.snake.change_direction((0, self.segment_size))
            elif event.key == pygame.K_LEFT:
                self.snake.change_direction((-self.segment_size, 0))
            elif event.key == pygame.K_RIGHT:
                self.snake.change_direction((self.segment_size, 0))
            elif event.key == pygame.K_r and self.game_over:
                # Restart game if R key is pressed and game is over
                self.restart_game()
                
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        snake_segments = self.snake.get_all_segments()
        food_position = self.food.get_position()
        
        # Check boundary collision
        if self.collision.check_boundary_collision(head_position):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
            
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake(
            initial_position=(self.screen_width // 2, self.screen_height // 2),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game session
        """
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                else:
                    self.handle_input(event)
                    
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_all_segments():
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
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw game over message if needed
            if self.game_over:
                game_over_font = pygame.font.Font(None, 72)
                game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
                restart_font = pygame.font.Font(None, 36)
                restart_text = restart_font.render("Press R to Restart", True, (255, 255, 255))
                
                screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2 - 50))
                screen.blit(restart_text, (self.screen_width//2 - 90, self.screen_height//2 + 20))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        return "Game ended successfully"