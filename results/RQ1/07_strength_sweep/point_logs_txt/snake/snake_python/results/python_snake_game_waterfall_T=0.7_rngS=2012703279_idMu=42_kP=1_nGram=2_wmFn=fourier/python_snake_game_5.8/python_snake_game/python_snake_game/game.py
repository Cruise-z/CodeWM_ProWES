"""
Game orchestration module for the Snake Game.

This module implements the main Game class which orchestrates the game loop,
manages the snake and food entities, and handles game state transitions.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, updates game state, and handles
    interactions between the snake, food, and collision detection.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600, 
                 segment_size: int = 20):
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up the clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        
        # Game state
        self.running = True
        self.score = 0
        self.game_over = False
        
    def handle_events(self) -> None:
        """
        Handle user input events such as keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs to change snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state including snake movement, food consumption,
        and collision detection.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.get_head_position()
        food_position = self.food.get_position()
        
        # Check if snake ate the food
        if Collision.check_collision_with_food(snake_head, food_position, self.segment_size):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food position
            self.food.randomize_position()
        
        # Check for collisions with self
        if Collision.check_collision_with_self(self.snake.get_all_positions(), self.segment_size):
            self.game_over = True
            
        # Check for collisions with walls
        if Collision.check_collision_with_walls(snake_head, 
                                               self.screen_width, 
                                               self.screen_height, 
                                               self.segment_size):
            self.game_over = True
    
    def draw(self) -> None:
        """
        Draw all game elements including the snake, food, and score.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        self.snake.draw(self.screen)
        
        # Draw the food
        self.food.draw(self.screen)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food = Food(grid_width=self.screen_width // self.segment_size,
                        grid_height=self.screen_height // self.segment_size,
                        segment_size=self.segment_size,
                        screen_width=self.screen_width,
                        screen_height=self.screen_height)
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            # Handle events
            self.handle_events()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control the frame rate
            self.clock.tick(10)  # 10 FPS for snake movement speed
            
        # Clean up Pygame resources
        pygame.quit()
        return None