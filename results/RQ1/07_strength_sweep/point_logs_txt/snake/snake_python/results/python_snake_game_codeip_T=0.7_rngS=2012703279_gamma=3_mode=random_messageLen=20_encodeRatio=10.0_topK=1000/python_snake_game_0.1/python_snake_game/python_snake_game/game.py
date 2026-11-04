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
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        # Game constants
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * segment_size,
                             self.grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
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
        snake_segments = self.snake.get_all_segments()
        food_position = self.food.get_position()
        
        # Check if snake ate food
        if self.collision.check_collision(snake_segments, food_position):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check wall collision
        head_position = self.snake.get_head_position()
        if self.collision.check_wall_collision(head_position):
            self.game_over = True
            
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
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
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling
        input, updating game state, and rendering the display.
        """
        running = True
        
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Show game over message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("Game Over!", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for a moment before quitting
            pygame.time.wait(2000)
            
        # Clean up
        pygame.quit()