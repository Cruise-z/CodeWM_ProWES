"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game loop, handles user input, updates game state,
    and renders the game画面.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 segment_size: int = 20) -> None:
        """
        Initialize the game with screen size and initial settings.
        
        Args:
            screen_size: Dimensions of the game window (width, height)
            initial_snake_position: Starting position for the snake
            segment_size: Size of each snake and food segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
        # Initialize game entities
        self.snake = Snake(initial_position=initial_snake_position,
                          segment_size=segment_size)
        self.food = Food(grid_size=(screen_size[0] // segment_size,
                                   screen_size[1] // segment_size),
                        segment_size=segment_size)
        self.collision = Collision(screen_size=screen_size,
                                  segment_size=segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Setup pygame
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game if space is pressed after game over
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
        
        # Check for collisions
        snake_positions = self.snake.get_all_positions()
        food_position = self.food.get_position()
        
        # Check if snake ate food
        if self.collision.check_collision(snake_positions, food_position):
            self.snake.grow()
            self.food.reset()
            self.score += 1
            
        # Check for wall collision
        if self.collision.check_wall_collision(snake_positions):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(snake_positions):
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_size[0]//2, self.screen_size[1]//2-20))
            restart_rect = restart_text.get_rect(center=(self.screen_size[0]//2, self.screen_size[1]//2+20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Update the display
        pygame.display.flip()
        
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game loop, and handles cleanup.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed to 10 FPS
            
        # Cleanup
        pygame.quit()