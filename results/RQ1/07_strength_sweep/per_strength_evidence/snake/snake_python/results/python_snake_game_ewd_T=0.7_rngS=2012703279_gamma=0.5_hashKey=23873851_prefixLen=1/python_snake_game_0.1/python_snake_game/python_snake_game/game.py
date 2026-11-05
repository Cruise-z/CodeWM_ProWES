"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision detection.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the gameplay.
    
    This class manages the game state, processes user input,
    updates game objects, and handles game events.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 20,
                 grid_height: int = 15,
                 segment_size: int = 20,
                 fps: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: Size of each grid cell in pixels
            fps: Frames per second for the game loop
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Game entities
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input to change snake direction and quit the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Change direction based on key pressed
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -self.segment_size))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, self.segment_size))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-self.segment_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((self.segment_size, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_boundary_collision(self.snake) or
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
    
    def draw(self) -> None:
        """
        Render the game state to the screen.
        
        Draws the snake, food, score, and game over message.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake segments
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
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake = Snake(
            initial_position=(self.screen_width // 2, self.screen_height // 2),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.draw()
            self.clock.tick(self.fps)
        
        # Clean up Pygame resources
        pygame.quit()