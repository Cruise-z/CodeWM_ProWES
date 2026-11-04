"""
Game orchestration module for the Snake Game.

This module implements the main game loop and handles the coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, controls the main game loop,
    and coordinates interactions between game entities.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game entities
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=self.grid_width,
                        grid_height=self.grid_height,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        
        # Initialize game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Set up the display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events,
        updates game objects, and renders the display until the game ends.
        """
        self.running = True
        self.game_over = False
        self.score = 0
        
        # Generate initial food
        self.food.generate_food()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if self.game_over and event.key == pygame.K_SPACE:
                        # Reset game when space is pressed after game over
                        self._reset_game()
                    elif not self.game_over:
                        # Handle direction changes during gameplay
                        self._handle_keydown(event.key)
            
            if not self.game_over:
                # Update game state
                self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS for consistent gameplay
            
        # Cleanup
        pygame.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pygame key code pressed
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the state of all game entities.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_collision_with_self(self.snake) or
            Collision.check_collision_with_boundary(self.snake, 
                                                  self.screen_width, 
                                                  self.screen_height, 
                                                  self.segment_size)):
            self.game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the display surface.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, 
                           (0, 255, 0),  # Green color
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
        
        # Draw food
        if not self.food.is_consumed():
            food_pixel_pos = self.food.get_pixel_position()
            pygame.draw.rect(self.screen,
                           (255, 0, 0),  # Red color
                           pygame.Rect(food_pixel_pos[0], food_pixel_pos[1],
                                     self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the game state and prepares for a new game session.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food = Food(grid_width=self.grid_width,
                        grid_height=self.grid_height,
                        segment_size=self.segment_size,
                        screen_width=self.screen_width,
                        screen_height=self.screen_height)
        self.game_over = False
        self.score = 0
        self.food.generate_food()