"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 fps: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            fps: Frames per second for game loop
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Game objects
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(segment_size, screen_width, screen_height)
        self.collision = Collision(segment_size, screen_width, screen_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction,
        preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar when game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current positions
        snake_head = self.snake.get_head_position()
        food_position = self.food.get_position()
        snake_segments = self.snake.get_all_segments()
        
        # Check for collisions
        collision_type = self.collision.check_collision(
            snake_head, food_position, snake_segments
        )
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self.game_over = True
        elif collision_type == "food":
            # Grow snake and generate new food
            self.snake.grow()
            self.score += 10
            self.food.generate_food()
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score display.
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
        if not self.food.is_consumed():
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self.food.get_position()[0],
                    self.food.get_position()[1],
                    self.segment_size,
                    self.segment_size
                )
            )
        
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
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling input, updating game state,
        rendering the display, and managing the frame rate.
        """
        self.running = True
        self.food.generate_food()  # Initialize food position
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(self.fps)